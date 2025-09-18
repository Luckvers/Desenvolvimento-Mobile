package com.example.exerccio1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Exercicio3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exercicio3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText editTextNome = findViewById(R.id.editTextNome);
        EditText editTextIdade = findViewById(R.id.editTextIdade);
        EditText editTextUF = findViewById(R.id.editTextUF);
        EditText editTextCidade = findViewById(R.id.editTextCidade);
        EditText editTextTelefone = findViewById(R.id.editTextTelefone);
        EditText editTextEmail = findViewById(R.id.editTextEmail);

        RadioGroup radioGroupTamanho = findViewById(R.id.radioGroupTamanho);
        RadioButton radioP = findViewById(R.id.radioP);
        RadioButton radioM = findViewById(R.id.radioM);
        RadioButton radioG = findViewById(R.id.radioG);
        RadioButton radioGG = findViewById(R.id.radioGG);

        CheckBox checkPreto = findViewById(R.id.checkPreto);
        CheckBox checkBranco = findViewById(R.id.checkBranco);
        CheckBox checkAzul = findViewById(R.id.checkAzul);
        CheckBox checkVermelho = findViewById(R.id.checkVermelho);
        CheckBox checkVerde = findViewById(R.id.checkVerde);
        CheckBox checkAmarelo = findViewById(R.id.checkAmarelo);

        TextView textViewResultado = findViewById(R.id.textViewResultado);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);

        btnCadastrar.setOnClickListener(v -> {
            // Validar campos obrigatórios
            if(editTextNome.getText().toString().isEmpty() ||
                    editTextIdade.getText().toString().isEmpty() ||
                    editTextUF.getText().toString().isEmpty() ||
                    editTextCidade.getText().toString().isEmpty() ||
                    editTextTelefone.getText().toString().isEmpty() ||
                    editTextEmail.getText().toString().isEmpty()) {

                Toast.makeText(getApplicationContext(), "Preencha todos os campos obrigatórios!", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedTamanhoId = radioGroupTamanho.getCheckedRadioButtonId();
            if(selectedTamanhoId == -1) {
                Toast.makeText(getApplicationContext(), "Selecione um tamanho!", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!checkPreto.isChecked() && !checkBranco.isChecked() && !checkAzul.isChecked() &&
                    !checkVermelho.isChecked() && !checkVerde.isChecked() && !checkAmarelo.isChecked()) {

                Toast.makeText(getApplicationContext(), "Selecione pelo menos uma cor!", Toast.LENGTH_SHORT).show();
                return;
            }

            String nome = editTextNome.getText().toString();
            String idade = editTextIdade.getText().toString();
            String uf = editTextUF.getText().toString();
            String cidade = editTextCidade.getText().toString();
            String telefone = editTextTelefone.getText().toString();
            String email = editTextEmail.getText().toString();

            String tamanho = "";
            if(radioP.isChecked()) tamanho = "P";
            else if(radioM.isChecked()) tamanho = "M";
            else if(radioG.isChecked()) tamanho = "G";
            else if(radioGG.isChecked()) tamanho = "GG";

            StringBuilder cores = new StringBuilder();
            if(checkPreto.isChecked()) cores.append("Preto, ");
            if(checkBranco.isChecked()) cores.append("Branco, ");
            if(checkAzul.isChecked()) cores.append("Azul, ");
            if(checkVermelho.isChecked()) cores.append("Vermelho, ");
            if(checkVerde.isChecked()) cores.append("Verde, ");
            if(checkAmarelo.isChecked()) cores.append("Amarelo, ");

            if(cores.length() > 0) {
                cores.setLength(cores.length() - 2);
            }

            String mensagem = "Cadastro realizado!\n\n" +
                    "Nome: " + nome + "\n" +
                    "Idade: " + idade + "\n" +
                    "UF: " + uf + "\n" +
                    "Cidade: " + cidade + "\n" +
                    "Telefone: " + telefone + "\n" +
                    "Email: " + email + "\n" +
                    "Tamanho: " + tamanho + "\n" +
                    "Cores: " + cores.toString();

            textViewResultado.setText(mensagem);
            Toast.makeText(getApplicationContext(), "Cadastro realizado com sucesso!", Toast.LENGTH_LONG).show();
        });
    }
}