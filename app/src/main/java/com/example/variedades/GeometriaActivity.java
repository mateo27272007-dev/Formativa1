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

public class GeometriaActivity extends AppCompatActivity {

    EditText edtX, edtY;
    Button btnCalcular;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_geometria);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtX = findViewById(R.id.edtX);
        edtY = findViewById(R.id.edtY);
        btnCalcular = findViewById(R.id.btnCalcularGeo);
        txtResultado = findViewById(R.id.txtResultadoGeo);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                try {
                    double x = Double.parseDouble(edtX.getText().toString());
                    double y = Double.parseDouble(edtY.getText().toString());

                    double distancia = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
                    txtResultado.setText("Distancia al origen: " + String.format("%.2f", distancia));
                } catch (Exception e) {
                    Toast.makeText(GeometriaActivity.this, "Por favor, ingrese las coordenadas", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}