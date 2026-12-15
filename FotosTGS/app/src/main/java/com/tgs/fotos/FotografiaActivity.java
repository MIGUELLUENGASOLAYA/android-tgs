package com.tgs.fotos;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class FotografiaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_fotografia);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Recibe la ruta que envió la cámara y muestra la foto
        String ruta = getIntent().getStringExtra("ruta");
        ImageView imgFoto = findViewById(R.id.imgFoto);
        imgFoto.setImageURI(Uri.fromFile(new File(ruta)));

        Button btnCancelar = findViewById(R.id.btnCancelar);
        Button btnAceptar = findViewById(R.id.btnAceptar);

        btnCancelar.setOnClickListener(v -> finish());      // vuelve al menú

        // Pasa la misma ruta al formulario
        btnAceptar.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormularioActivity.class);
            intent.putExtra("ruta", ruta);
            startActivity(intent);
            finish();
        });
    }
}