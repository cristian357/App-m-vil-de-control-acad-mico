package com.example.controlacademico;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class MainActivity extends AppCompatActivity {

    private EditText editNombre, editFicha;
    private Button btnGuardar;
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular componentes del XML
        editNombre = findViewById(R.id.editNombre);
        editFicha = findViewById(R.id.editFicha);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Configurar el botón para que guarde al hacer clic
        btnGuardar.setOnClickListener(v -> {
            String nombre = editNombre.getText().toString().trim();
            String ficha = editFicha.getText().toString().trim();

            if (nombre.isEmpty() || ficha.isEmpty()) {
                Toast.makeText(this, "Por favor llene todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                insertarEstudiante(nombre, ficha);
            }
        });
    }

    private void insertarEstudiante(String nombre, String ficha) {
        String supabaseUrl = "https://dxvbinamyiphdeldphuy.supabase.co/rest/v1/estudiantes";
        String apiKey = "sb_publishable_5LKmCYBT5TfQTs6jxfmIpA_werP_wxE";

        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");

        // El JSON ahora usa las variables que el usuario escribió
        String json = "{ \"nombre\": \"" + nombre + "\", \"ficha\": \"" + ficha + "\" }";

        if (mediaType == null) return;
        RequestBody body = RequestBody.create(json, mediaType);

        Request request = new Request.Builder()
                .url(supabaseUrl)
                .post(body)
                .addHeader("apikey", apiKey)
                .addHeader("Authorization", "Bearer " + apiKey)
                .addHeader("Content-Type", "application/json")
                .addHeader("Prefer", "return=minimal")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> Toast.makeText(MainActivity.this,
                        "Error de conexión: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                try (Response res = response) {
                    if (res.isSuccessful()) {
                        runOnUiThread(() -> {
                            Toast.makeText(MainActivity.this, "¡Guardado exitosamente!", Toast.LENGTH_SHORT).show();
                            // Limpiar los campos después de guardar
                            editNombre.setText("");
                            editFicha.setText("");
                        });
                    } else {
                        // Manejo de error si Supabase rechaza la petición
                        ResponseBody responseBody = res.body();
                        String errorMsg = (responseBody != null) ? responseBody.string() : "Error desconocido";
                        runOnUiThread(() -> Toast.makeText(MainActivity.this,
                                "Fallo al guardar: " + errorMsg, Toast.LENGTH_LONG).show());
                    }
                }
            }
        });
    }
}