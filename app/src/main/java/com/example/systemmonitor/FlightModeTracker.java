package com.example.systemmonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class FlightModeTracker extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null &&
                intent.getAction().equals(Intent.ACTION_AIRPLANE_MODE_CHANGED)) {

            boolean isEnabled = intent.getBooleanExtra("state", false);

            String displayMessage = isEnabled ?
                    "Mode Avion: ACTIVE" :
                    "Mode Avion: DESACTIVE";

            Toast.makeText(context, displayMessage, Toast.LENGTH_SHORT).show();
        }
    }
}