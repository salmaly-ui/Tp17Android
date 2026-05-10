package com.example.systemmonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MessageReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();

        if (action != null && action.equals("com.example.systemmonitor.TEST_SIGNAL")) {
            String content = intent.getStringExtra("notification");

            if (content != null) {
                Toast.makeText(context, "Recu: " + content, Toast.LENGTH_SHORT).show();
            }
        }
    }
}