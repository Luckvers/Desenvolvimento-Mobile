package com.example.exerccio1;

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

public class Exercicio2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exercicio2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView textViewResultado = findViewById(R.id.textViewResultado);

        EditText editTextNumero1 = findViewById(R.id.editTextNumero1);
        editTextNumero1.setHint("Digite o Primeiro Número:");

        EditText editTextNumero2 = findViewById(R.id.editTextNumero2);
        editTextNumero2.setHint("Digite o Segundo Número:");

        Button btnSomar = findViewById(R.id.btnSomar);

        btnSomar.setOnClickListener(v->{
            double num1 = Double.parseDouble(editTextNumero1.getText().toString());
            double num2 = Double.parseDouble(editTextNumero2.getText().toString());
            double resultado = num1 + num2;

            textViewResultado.setText("Resultado: " + resultado);
            Toast.makeText(getApplicationContext(), "Soma: " +resultado, Toast.LENGTH_SHORT).show();
        });

        Button btnSubtrair = findViewById(R.id.btnSubtrair);

        btnSubtrair.setOnClickListener(view -> {
            double num1 = Double.parseDouble(editTextNumero1.getText().toString());
            double num2 = Double.parseDouble(editTextNumero2.getText().toString());
            double resultado = num1 - num2;

            textViewResultado.setText("Resultado: " + resultado);
            Toast.makeText(getApplicationContext(),"Subtração: " +resultado, Toast.LENGTH_SHORT).show();
        });
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);

        btnMultiplicar.setOnClickListener(view -> {
            double num1 = Double.parseDouble(editTextNumero1.getText().toString());
            double num2 = Double.parseDouble(editTextNumero2.getText().toString());
            double resultado = num1 * num2;

            textViewResultado.setText("Resultado: " + resultado);
            Toast.makeText(getApplicationContext(),"Multiplicação: " + resultado, Toast.LENGTH_SHORT).show();
        });

        Button btnDividir = findViewById(R.id.btnDividir);

        btnDividir.setOnClickListener(view -> {
            double num1 = Double.parseDouble(editTextNumero1.getText().toString());
            double num2 = Double.parseDouble(editTextNumero2.getText().toString());
            double resultado = num1 / num2;

            textViewResultado.setText("Resultado: " + resultado);
            Toast.makeText(getApplicationContext(),"Divisão: " + resultado, Toast.LENGTH_SHORT).show();
        });
    }
}