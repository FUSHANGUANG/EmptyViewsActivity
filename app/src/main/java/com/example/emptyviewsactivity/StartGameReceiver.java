package com.example.emptyviewsactivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class StartGameReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "游戏开始，祝你好运！", Toast.LENGTH_SHORT).show();
    }
}
