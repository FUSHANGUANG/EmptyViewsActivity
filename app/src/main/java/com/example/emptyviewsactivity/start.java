package com.example.emptyviewsactivity;

import android.app.ActionBar;
import androidx.activity.ComponentActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class start extends ComponentActivity {
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        ActionBar bar = getActionBar();
        if (bar != null) {
            bar.hide();                    // 只隐藏本页的操作栏
        }

        setContentView(R.layout.inerface);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, systemBars.bottom);
            return insets;
        });

        Button button = (Button)findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                Intent intent = new Intent(start.this, MainActivity.class);
                startActivity(intent);
                Intent bc = new Intent("com.example.emptyviewsactivity.START_GAME");
                bc.setClass(start.this, StartGameReceiver.class);   // ← 关键，不能少
                sendBroadcast(bc);
            }
        });


    }
}
