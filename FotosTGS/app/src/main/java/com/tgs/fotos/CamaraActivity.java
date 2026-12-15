package com.tgs.fotos;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.view.LifecycleCameraController;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class CamaraActivity extends AppCompatActivity {

    private LifecycleCameraController camara;

    // Qué hacer cuando el usuario responde si permite usar la cámara
    private final ActivityResultLauncher<String> pedirPermiso =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), concedido -> {
                if (concedido) {
                    iniciarCamara();
                } else {
                    Toast.makeText(this, "Se necesita el permiso de cámara", Toast.LENGTH_LONG).show();
                    finish();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_camara);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnCancelar = findViewById(R.id.btnCancelar);
        Button btnAceptar = findViewById(R.id.btnAceptar);

        btnCancelar.setOnClickListener(v -> finish());      // vuelve al menú
        btnAceptar.setOnClickListener(v -> tomarFoto());

        // ¿Ya tiene permiso? Si no, lo pide
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            iniciarCamara();
        } else {
            pedirPermiso.launch(Manifest.permission.CAMERA);
        }
    }

    // Enciende la cámara y la muestra en el visor
    private void iniciarCamara() {
        PreviewView visor = findViewById(R.id.visor);
        camara = new LifecycleCameraController(this);
        camara.bindToLifecycle(this);
        visor.setController(camara);
    }

    // Guarda la foto como archivo y pasa su ruta a la siguiente pantalla
    private void tomarFoto() {
        if (camara == null) return;

        File archivo = new File(getFilesDir(), "foto_" + System.currentTimeMillis() + ".jpg");
        ImageCapture.OutputFileOptions opciones =
                new ImageCapture.OutputFileOptions.Builder(archivo).build();

        camara.takePicture(opciones, ContextCompat.getMainExecutor(this),
                new ImageCapture.OnImageSavedCallback() {
                    @Override
                    public void onImageSaved(@NonNull ImageCapture.OutputFileResults resultado) {
                        Intent intent = new Intent(CamaraActivity.this, FotografiaActivity.class);
                        intent.putExtra("ruta", archivo.getAbsolutePath());
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onError(@NonNull ImageCaptureException error) {
                        Toast.makeText(CamaraActivity.this, "No se pudo tomar la foto", Toast.LENGTH_LONG).show();
                    }
                });
    }
}