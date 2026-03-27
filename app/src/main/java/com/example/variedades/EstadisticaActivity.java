package com.example.variedades;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EstadisticaActivity extends AppCompatActivity {

    EditText edtDatos;
    Button btnOrdenar;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_estadistica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtDatos = findViewById(R.id.edtDatos);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        txtResultado = findViewById(R.id.txtResultadoEst);

        btnOrdenar.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                String input = edtDatos.getText().toString();
                if (input.isEmpty()) {
                    Toast.makeText(EstadisticaActivity.this, "Ingrese datos", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    String[] parts = input.split(",");
                    List<Double> numeros = new ArrayList<>();
                    for (String s : parts) {
                        numeros.add(Double.parseDouble(s.trim()));
                    }

                    Collections.sort(numeros);

                    StringBuilder sb = new StringBuilder("Datos ordenados:\n");
                    for (int i = 0; i < numeros.size(); i++) {
                        sb.append(numeros.get(i));
                        if (i < numeros.size() - 1) {
                            sb.append(", ");
                        }
                    }
                    txtResultado.setText(sb.toString());
                } catch (Exception e) {
                    Toast.makeText(EstadisticaActivity.this, "Error en el formato. Use números separados por comas.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}