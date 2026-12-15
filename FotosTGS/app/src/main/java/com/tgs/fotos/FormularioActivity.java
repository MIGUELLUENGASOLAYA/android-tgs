package com.tgs.fotos;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class FormularioActivity extends AppCompatActivity {

    private EditText txtNombre;
    private EditText txtDescripcion;
    private String ruta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_formulario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // ime() es el teclado: así no tapa los campos
            Insets espacio = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(espacio.left, espacio.top, espacio.right, espacio.bottom);
            return insets;
        });

        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        Button btnCancelar = findViewById(R.id.btnCancelar);
        Button btnAceptar = findViewById(R.id.btnAceptar);

        // En los dos modos se muestra la foto
        ruta = getIntent().getStringExtra("ruta");
        ImageView imgFoto = findViewById(R.id.imgFoto);
        imgFoto.setImageURI(Uri.fromFile(new File(ruta)));

        // Si llega un nombre, la foto ya existe: viene del listado
        boolean soloConsulta = getIntent().hasExtra("nombre");

        if (soloConsulta) {
            txtNombre.setText(getIntent().getStringExtra("nombre"));
            txtDescripcion.setText(getIntent().getStringExtra("descripcion"));
            txtNombre.setEnabled(false);
            txtDescripcion.setEnabled(false);
            btnCancelar.setVisibility(View.GONE);
            btnAceptar.setOnClickListener(v -> finish());   // vuelve al listado
        } else {
            btnCancelar.setOnClickListener(v -> finish());  // vuelve al menú
            btnAceptar.setOnClickListener(v -> guardar());
        }
    }

    private void guardar() {
        String nombre = txtNombre.getText().toString().trim();
        String descripcion = txtDescripcion.getText().toString().trim();

        if (nombre.isEmpty()) {
            txtNombre.setError("Escribe un nombre");
            return;
        }

        FotoDbHelper db = new FotoDbHelper(this);
        long id = db.insertar(nombre, descripcion, ruta);
        db.close();

        if (id == -1) {
            Toast.makeText(this, "No se pudo guardar", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Fotografía guardada", Toast.LENGTH_SHORT).show();
            finish();                                       // vuelve al menú
        }
    }
}