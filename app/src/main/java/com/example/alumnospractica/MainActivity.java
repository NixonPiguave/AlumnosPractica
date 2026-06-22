package com.example.alumnospractica;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final String SUPABASE_URL =
            "https://wddgwieumrujghykafwr.supabase.co/rest/v1/alumnos?select=*";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView txtAlumnos = findViewById(R.id.txtAlumnos);
        txtAlumnos.setText(R.string.cargando_alumnos);

        cargarAlumnos(txtAlumnos);
    }

    private void cargarAlumnos(TextView txtAlumnos) {
        String apiKey = BuildConfig.SUPABASE_API_KEY;
        if (apiKey.isEmpty()) {
            txtAlumnos.setText(R.string.configurar_supabase_api_key);
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                SUPABASE_URL,
                null,
                response -> {
                    try {
                        StringBuilder texto = new StringBuilder();
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject alumno = response.getJSONObject(i);
                            texto.append((i + 1)).append(".- ")
                                    .append(alumno.optString("APELLIDOS Y NOMBRES", "")).append("\n");
                            texto.append("Cédula: ")
                                    .append(alumno.optString("CÉDULA", "")).append("\n");
                            texto.append("Correo: ")
                                    .append(alumno.optString("CORREO INSTITUCIONAL", "")).append("\n");
                            texto.append("Correo Microsoft: ")
                                    .append(alumno.optString("CORREO INSTITUCIONAL MICROSOFT", "")).append("\n\n");
                        }
                        txtAlumnos.setText(texto.toString());
                    } catch (Exception e) {
                        txtAlumnos.setText(getString(R.string.error_procesando_datos, e.getMessage()));
                    }
                },
                error -> txtAlumnos.setText(getString(R.string.error_api, error.toString()))
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("apikey", apiKey);
                headers.put("Authorization", "Bearer " + apiKey);
                return headers;
            }
        };

        queue.add(request);
    }
}
