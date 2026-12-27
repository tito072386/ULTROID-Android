package com.unvikingo.ultroidlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView texto = new TextView(this);
        texto.setText("ULTROID\n\nTu Userbot está listo para comenzar.");
        texto.setTextSize(22);
        texto.setGravity(17);
        setContentView(texto);
    }
}
