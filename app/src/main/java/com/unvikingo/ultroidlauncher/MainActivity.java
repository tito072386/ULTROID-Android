package com.unvikingo.ultroidlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 60, 35, 35);
        layout.setGravity(17);

        TextView titulo = new TextView(this);
        titulo.setText("ULTROID\nTu Userbot");
        titulo.setTextSize(27);
        titulo.setGravity(17);

        Button iniciar = new Button(this);
        iniciar.setText("INICIAR ULTROID"); 

        iniciar.setOnClickListener(v -> {
                 Intent intent = new Intent();
intent.setClassName(
    "com.termux",
    "com.termux.app.TermuxActivity"
);

            if (intent != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this,
                    "Termux no está instalado",
                    Toast.LENGTH_LONG).show();
            }
        });

        layout.addView(titulo);
        layout.addView(iniciar);

        setContentView(layout);
    }
}
