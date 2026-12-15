package com.tgs.fotos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Trae los botones del XML
        Button btnTomarFoto = findViewById(R.id.btnTomarFoto);
        Button btnListado = findViewById(R.id.btnListado);

        // Al tocarlos, abre la pantalla correspondiente
        btnTomarFoto.setOnClickListener(v ->
                startActivity(new Intent(this, CamaraActivity.class)));

        btnListado.setOnClickListener(v ->
                startActivity(new Intent(this, ListadoActivity.class)));
    }
}