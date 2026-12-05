package com.example.patrolapp;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.Manifest;
import android.widget.TextView;

public class dashboard extends AppCompatActivity {

    private static final int RequestCallPerm = 1;
    private static final String PhoneNumber = "tel:+6983506385";

    private Button exitApp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button accountDetailsBtn = findViewById(R.id.buttonAD);
        accountDetailsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAccountDetailsDialog();
            }
        });

        //logout
        Button butlogout = findViewById(R.id.buttonlogout);
        butlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SessionManager session = new SessionManager(dashboard.this);
                session.logout();


                Intent intent = new Intent(dashboard.this, Login.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }


        });

        exitApp = findViewById(R.id.exitApp);
        exitApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });




        Button butCR = findViewById(R.id.buttonCR);
        butCR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, CurrentRoute.class);
                startActivity(intent);
            }
        });


        Button callButton = findViewById(R.id.buttoncall);
        callButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makePhoneCall();
            }
        });



    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == RequestCallPerm) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                makePhoneCall();
            }
        }
    }
    private void makePhoneCall() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, RequestCallPerm);
        } else {
            startActivity(new Intent(Intent.ACTION_CALL, Uri.parse(PhoneNumber)));
        }
    }
    private void showAccountDetailsDialog() {

        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.acount_details, null);


        TextView fullNameTextView = view.findViewById(R.id.full_name);
        TextView emailTextView = view.findViewById(R.id.email);
        TextView useridTextView = view.findViewById(R.id.userid);


        SessionManager session = new SessionManager(this);
        String fullName = session.getFullName();
        String email = session.getEmail();
        int userid = session.getUserId();


        fullNameTextView.setText("Full Name: " + fullName);
        emailTextView.setText("Email: " + email);
        useridTextView.setText("User ID: " + userid);


        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Account Details");
        builder.setView(view);
        builder.setPositiveButton("Close", null);
        builder.show();
    }
}