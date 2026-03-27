package com.example.variedades;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button suma, resta, mul, div;
    EditText n1, n2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        suma = (Button) findViewById(R.id.btnsuma);
        resta = (Button) findViewById(R.id.btnresta);
        mul = (Button) findViewById(R.id.btnmultiplicar);
        div = (Button) findViewById(R.id.btndividir);
        n1 = (EditText) findViewById(R.id.txt1);
        n2 = (EditText) findViewById(R.id.txt2);

        suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double s = Double.parseDouble(n1.getText().toString()) +
                            Double.parseDouble(n2.getText().toString());
                    Toast.makeText(getApplicationContext(), "La suma es " + s, Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "Ingrese números válidos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double r = Double.parseDouble(n1.getText().toString()) -
                            Double.parseDouble(n2.getText().toString());
                    Toast.makeText(getApplicationContext(), "La resta es " + r, Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "Ingrese números válidos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double m = Double.parseDouble(n1.getText().toString()) *
                            Double.parseDouble(n2.getText().toString());
                    Toast.makeText(getApplicationContext(), "La multiplicacion es " + m, Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "Ingrese números válidos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double d1 = Double.parseDouble(n1.getText().toString());
                    double d2 = Double.parseDouble(n2.getText().toString());
                    if (d2 != 0) {
                        double res = d1 / d2;
                        Toast.makeText(getApplicationContext(), "La division es " + res, Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(getApplicationContext(), "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "Ingrese números válidos", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}