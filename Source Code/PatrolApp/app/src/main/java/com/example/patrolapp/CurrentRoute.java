package com.example.patrolapp;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import android.Manifest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.model.MarkerOptions;


public class CurrentRoute extends AppCompatActivity implements OnMapReadyCallback {

    private TextView routeName;
    private RecyclerView recyclerView;
    private CheckpointAdapter adapter;
    private List<Checkpoint> checkpointList = new ArrayList<>();

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_current_route);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button butCR = findViewById(R.id.buttonlbackd1);
        butCR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CurrentRoute.this, dashboard.class);
                startActivity(intent);
            }
        });

        routeName = findViewById(R.id.textViewRN);
        recyclerView = findViewById(R.id.recyclerViewCR);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        adapter = new CheckpointAdapter(checkpointList, this);
        recyclerView.setAdapter(adapter);

        SessionManager session = new SessionManager(this);
        int userId = session.getUserId();

        fetchActiveRoute(userId);
        adapter.setOnItemClickListener(checkpoint -> showNoteDialog(checkpoint));


        SupportMapFragment myMap = ((SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map1));
        myMap.getMapAsync(this);
    }

    private void fetchActiveRoute(int userId) {
        new Thread(() -> {
            try {
                URL url = new URL("http://10.0.2.2:3000/api/userRoutesGet/active");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setDoOutput(true);

                String jsonInputString = "{\"userId\":" + userId + "}";
                Log.d("API Call", "Fetching active route for user: " + userId);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(jsonInputString.getBytes(), 0, jsonInputString.length());
                }

                int responseCode = conn.getResponseCode();
                Log.d("API Response Code", String.valueOf(responseCode));

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }

                Log.d("API Response", response.toString());
                parseResponse(response.toString());
            } catch (Exception e) {
                Log.e("API Error", "Error in API call", e);
            }
        }).start();
    }

    private void parseResponse(String jsonResponse) {
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            String routeDescription = jsonObject.getJSONObject("route").getString("description");
            JSONArray checkpointsArray = jsonObject.getJSONArray("checkpoints");

            routeName.setText(routeDescription);
            checkpointList.clear();

            for (int i = 0; i < checkpointsArray.length(); i++) {
                JSONObject checkpointJson = checkpointsArray.getJSONObject(i);
                Checkpoint checkpoint = new Checkpoint(
                        checkpointJson.getInt("id"),
                        checkpointJson.getString("description"),
                        checkpointJson.getInt("is_done"),
                        checkpointJson.optString("time_completed", "N/A"),
                        checkpointJson.getInt("order"),
                        checkpointJson.optString("user_notes", ""),
                        checkpointJson.getDouble("Lat"),
                        checkpointJson.getDouble("Lng")
                );
                checkpointList.add(checkpoint);
            }


            checkpointList.sort(Comparator.comparingInt(Checkpoint::getOrder));


            runOnUiThread(() -> {
                adapter.notifyDataSetChanged();
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void showNoteDialog(Checkpoint checkpoint) {
        View dialogView = getLayoutInflater().inflate(R.layout.checkpoint_notes, null);
        EditText inputNotes = dialogView.findViewById(R.id.input_notes);
        TextView title = dialogView.findViewById(R.id.checkpointDialogTitle);

        // null check για τα notes
        String safeNotes = checkpoint.getUserNotes();
        if (safeNotes == null || safeNotes.equalsIgnoreCase("null")) {
            safeNotes = "";
        }
        inputNotes.setText(safeNotes);
        inputNotes.setSelection(safeNotes.length());

        title.setText("Notes for: " + checkpoint.getDescription());

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        Button saveBtn = dialogView.findViewById(R.id.save_button);
        saveBtn.setOnClickListener(v -> {
            String newNotes = inputNotes.getText().toString().trim();
            updateCheckpointNotes(checkpoint.getId(), newNotes);
            checkpoint.setUserNotes(newNotes);
            adapter.notifyDataSetChanged();
            dialog.dismiss();
        });

        dialog.show();
    }


    private void updateCheckpointNotes(int checkpointId, String notes) {
        new Thread(() -> {
            try {
                URL url = new URL("http://10.0.2.2:3000/api/checkpointUpdate");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setDoOutput(true);

                JSONObject jsonInput = new JSONObject();
                jsonInput.put("checkpoint_id", checkpointId);
                jsonInput.put("user_notes", notes);

                try (OutputStream os = conn.getOutputStream()) {
                    os.write(jsonInput.toString().getBytes());
                }

                int responseCode = conn.getResponseCode();
                Log.d("API UPDATE", "Response Code: " + responseCode);

                if (responseCode == 200) {
                    Log.d("API UPDATE", "Checkpoint updated successfully");
                }

            } catch (Exception e) {
                Log.e("API UPDATE", "Error updating checkpoint", e);
            }
        }).start();
    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    1);
            return;
        }

        myMap.setMyLocationEnabled(true);


        FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        LatLng userLatLng = new LatLng(location.getLatitude(), location.getLongitude());

                        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(userLatLng, 17));
                    }
                });


        addMarkersToMap();
    }


    private void addMarkersToMap() {

        for (Checkpoint checkpoint : checkpointList) {
            if (checkpoint.getLatitude() != 0 && checkpoint.getLongitude() != 0) {
                LatLng checkpointLatLng = new LatLng(checkpoint.getLatitude(), checkpoint.getLongitude());
                myMap.addMarker(new MarkerOptions()
                        .position(checkpointLatLng)
                        .title(checkpoint.getDescription()));
            }
        }
    }



}