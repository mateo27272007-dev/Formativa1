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

public class FisicaActivity extends AppCompatActivity {

    EditText edtVi, edtA, edtT;
    Button btnCalcular;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fisica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtVi = findViewById(R.id.edtVi);
        edtA = findViewById(R.id.edtA);
        edtT = findViewById(R.id.edtT);
        btnCalcular = findViewById(R.id.btnCalcularFisica);
        txtResultado = findViewById(R.id.txtResultadoFisica);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                try {
                    double vi = Double.parseDouble(edtVi.getText().toString());
                    double a = Double.parseDouble(edtA.getText().toString());
                    double t = Double.parseDouble(edtT.getText().toString());

                    double vf = vi + (a * t);
                    txtResultado.setText("Velocidad Final: " + vf + " m/s");
                } catch (Exception e) {
                    Toast.makeText(FisicaActivity.this, "Por favor, ingrese todos los datos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}