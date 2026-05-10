package com.example.systemmonitor;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private FlightModeTracker flightTracker;
    private boolean isTrackingActive = false;
    private Button trackingButton;
    private Button sendSignalButton;
    private TextView statusDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        flightTracker = new FlightModeTracker();

        statusDisplay = findViewById(R.id.statusDisplay);
        trackingButton = findViewById(R.id.trackingButton);
        sendSignalButton = findViewById(R.id.sendSignalButton);

        trackingButton.setOnClickListener(view -> toggleFlightTracking());
        sendSignalButton.setOnClickListener(view -> dispatchInternalSignal());
    }

    private void toggleFlightTracking() {
        if (!isTrackingActive) {
            IntentFilter filter = new IntentFilter();
            filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED);

            registerReceiver(flightTracker, filter);
            isTrackingActive = true;

            statusDisplay.setText("Statut: Surveillance active");
            trackingButton.setText("Desactiver surveillance");
        } else {
            unregisterReceiver(flightTracker);
            isTrackingActive = false;

            statusDisplay.setText("Statut: Surveillance inactive");
            trackingButton.setText("Activer surveillance");
        }
    }

    private void dispatchInternalSignal() {
        Intent signal = new Intent("com.example.systemmonitor.TEST_SIGNAL");
        signal.putExtra("notification", "Signal de test envoye");
        sendBroadcast(signal);

        Toast.makeText(this, "Signal transmis", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        if (isTrackingActive) {
            unregisterReceiver(flightTracker);
        }
        super.onDestroy();
    }
}