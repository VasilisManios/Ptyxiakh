package com.example.patrolapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Handler;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Login extends AppCompatActivity {

    EditText fullnamelogin, passwordlogin;
    Button buttonlogin;

    Handler mainHandler = new Handler(Looper.getMainLooper());


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

        fullnamelogin = findViewById(R.id.fullnameLogtxt);
        passwordlogin = findViewById(R.id.passwordlogtxt);
        buttonlogin = findViewById(R.id.buttonlog);

        buttonlogin.setOnClickListener(view -> {
            String fullName = fullnamelogin.getText().toString().trim();
            String password = passwordlogin.getText().toString().trim();

            if (!fullName.isEmpty() && !password.isEmpty()) {
                loginUser(fullName, password);
            } else {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            }
        });


        TextView txtReg = findViewById(R.id.RegisterText);
        txtReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Registration.class);
                startActivity(intent);
            }
        });



        SessionManager session = new SessionManager(this);
        if (session.isLoggedIn()) {
            // επιστροφή στο dashboard
            Intent intent = new Intent(Login.this, dashboard.class);
            startActivity(intent);
            finish();
            return;
        }
    }


    private void loginUser(String fullName, String password) {
        new Thread(() -> {
            try {
                // to url λειτουργεί μόνο στον emulator και όχι σε κινητή συσκευή
                URL url = new URL("http://10.0.2.2:3000/api/userLogin/login");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setDoOutput(true);

                JSONObject jsonInput = new JSONObject();
                jsonInput.put("full_name", fullName);
                jsonInput.put("password", password);

                OutputStream os = conn.getOutputStream();
                os.write(jsonInput.toString().getBytes("UTF-8"));
                os.close();

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                reader.close();
                conn.disconnect();


                mainHandler.post(() -> handleLoginResponse(sb.toString()));

            } catch (Exception e) {
                e.printStackTrace();
                mainHandler.post(() -> Toast.makeText(Login.this, "Login failed", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
    private void handleLoginResponse(String response) {
        try {
            JSONObject json = new JSONObject(response);
            String message = json.getString("message");
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();

            if ("Login successful".equals(message)) {
                int userId = json.getInt("user_id");
                String fullName = json.getString("full_name");
                String email = json.getString("email");


                SessionManager session = new SessionManager(Login.this);
                session.saveUser(userId, fullName, email);


                Intent intent = new Intent(Login.this, dashboard.class);
                startActivity(intent);
                finish();
            }

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Invalid server response", Toast.LENGTH_SHORT).show();
        }
    }
}
