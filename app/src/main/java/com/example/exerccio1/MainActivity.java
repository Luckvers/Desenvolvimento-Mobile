package com.example.exerccio1;

import android.content.Intent;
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
        EditText editText = findViewById(R.id.editTextNome);
        editText.setHint("Digite seu nome");

        EditText editText2 = findViewById(R.id.editTextIdade);
        editText2.setHint("Digite sua Idade");

        Button buttonVerificar = findViewById(R.id.buttonVerificar);
        buttonVerificar.setOnClickListener(v -> {
            String idadeStr = editText2.getText().toString();

            try {
                int idade = Integer.parseInt(idadeStr);

                if (idade >= 18) {
                    Toast.makeText(getApplicationContext(), "é maior de idade!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "é menor de idade!", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(getApplicationContext(), "Ditige uma idade válida", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void carregarExercicio2(View view) {
        Intent intent = new Intent(MainActivity.this, Exercicio2.class);
        startActivity(intent);
    }

    public void carregarExercicio3(View view) {
        Intent intent = new Intent(MainActivity.this, Exercicio3.class);
        startActivity(intent);
    }
}