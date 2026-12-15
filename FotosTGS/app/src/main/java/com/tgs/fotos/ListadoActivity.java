package com.tgs.fotos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ListadoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_listado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Lee las fotos de SQLite
        FotoDbHelper db = new FotoDbHelper(this);
        List<Foto> fotos = db.listar();
        db.close();

        // 2. Las muestra en la lista
        ListView lstFotos = findViewById(R.id.lstFotos);
        lstFotos.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, fotos));

        // 3. Al tocar una, abre el formulario con sus datos
        lstFotos.setOnItemClickListener((lista, fila, posicion, id) -> {
            Foto foto = fotos.get(posicion);
            Intent intent = new Intent(this, FormularioActivity.class);
            intent.putExtra("nombre", foto.getNombre());
            intent.putExtra("descripcion", foto.getDescripcion());
            intent.putExtra("ruta", foto.getRuta());
            startActivity(intent);
        });

        Button btnAceptar = findViewById(R.id.btnAceptar);
        btnAceptar.setOnClickListener(v -> finish());       // vuelve al menú
    }
}