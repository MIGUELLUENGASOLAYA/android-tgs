package com.tgs.clima;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    // Servicio REST del tiempo, con las coordenadas de Bogotá
    private static final String URL_CLIMA = "https://api.open-meteo.com/v1/forecast"
            + "?latitude=4.61&longitude=-74.08"
            + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m"
            + "&timezone=auto";

    private TextView txtInfo;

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

        txtInfo = findViewById(R.id.txtInfo);
        Button btnLeer = findViewById(R.id.btnLeer);
        btnLeer.setOnClickListener(v -> consultarClima());
    }

    private void consultarClima() {
        txtInfo.setText(R.string.leyendo);

        // La red va en otro hilo para no congelar la pantalla
        new Thread(() -> {
            try {
                String json = leerRest();
                JSONObject actual = new JSONObject(json).getJSONObject("current");

                String texto = "Bogotá"
                        + "\n\nTemperatura: " + actual.getDouble("temperature_2m") + " °C"
                        + "\nHumedad: " + actual.getInt("relative_humidity_2m") + " %"
                        + "\nViento: " + actual.getDouble("wind_speed_10m") + " km/h"
                        + "\n\nActualizado: " + actual.getString("time").replace("T", " ");

                runOnUiThread(() -> txtInfo.setText(texto));
            } catch (Exception e) {
                runOnUiThread(() -> txtInfo.setText(R.string.error_rest));
            }
        }).start();
    }

    // Hace el GET y devuelve el JSON como texto
    private String leerRest() throws IOException {
        HttpURLConnection conexion = (HttpURLConnection) new URL(URL_CLIMA).openConnection();
        conexion.setConnectTimeout(10000);
        conexion.setReadTimeout(10000);

        try (BufferedReader lector = new BufferedReader(
                new InputStreamReader(conexion.getInputStream()))) {
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = lector.readLine()) != null) {
                respuesta.append(linea);
            }
            return respuesta.toString();
        } finally {
            conexion.disconnect();
        }
    }
}