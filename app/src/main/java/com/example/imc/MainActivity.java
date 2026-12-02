package com.example.imc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPrenom, etPoids, etTaille;
    private RadioButton rbHomme, rbFemme;
    private Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);

        btnCalculer.setOnClickListener(v -> calculer());
    }

    private void calculer() {
        String prenom = etPrenom.getText().toString().trim();
        String sPoids = etPoids.getText().toString().trim().replace(',', '.');
        String sTaille = etTaille.getText().toString().trim().replace(',', '.');

        if (prenom.isEmpty() || sPoids.isEmpty() || sTaille.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        double poids, taille;
        try {
            poids = Double.parseDouble(sPoids);
            taille = Double.parseDouble(sTaille);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Valeurs numériques invalides", Toast.LENGTH_SHORT).show();
            return;
        }
        if (poids <= 0 || taille <= 0) {
            Toast.makeText(this, "Poids et taille doivent être positifs", Toast.LENGTH_SHORT).show();
            return;
        }

        // IMC = poids / taille^2
        double imc = poids / (taille * taille);

        // Intent explicite + transfert des données vers la 2e activité
        Intent intent = new Intent(MainActivity.this, ResultatActivity.class);
        intent.putExtra("prenom", prenom);
        intent.putExtra("homme", rbHomme.isChecked());
        intent.putExtra("imc", imc);
        startActivity(intent);
    }
}
