package com.example.imc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

public class ResultatActivity extends AppCompatActivity {

    private static final String NUMERO = "123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);

        TextView textIMC = findViewById(R.id.textIMC);
        TextView textETAT = findViewById(R.id.textETAT);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnCall = findViewById(R.id.btnCall);

        // Récupération des données envoyées par MainActivity
        Intent intent = getIntent();
        String prenom = intent.getStringExtra("prenom");
        boolean homme = intent.getBooleanExtra("homme", true);
        double imc = intent.getDoubleExtra("imc", 0);

        String civilite = homme ? "Monsieur" : "Madame";
        textIMC.setText(String.format(Locale.US, "%s %s votre IMC est : %.2f", civilite, prenom, imc));

        // Interprétation OMS
        String etat;
        int couleur;
        if (imc < 18.5) {
            etat = "maigreur";
            couleur = R.color.colorOrange;
        } else if (imc <= 25) {
            etat = "normal";
            couleur = R.color.colorGreen;
        } else if (imc <= 30) {
            etat = "surpoids";
            couleur = R.color.colorOrange;
        } else {
            etat = "obésité";
            couleur = R.color.colorRed;
        }
        textETAT.setText(etat);
        textETAT.setTextColor(ContextCompat.getColor(this, couleur));

        // Activité 2 : retour à l'activité principale
        btnBack.setOnClickListener(v -> finish());

        // Activité 3 : intent implicite vers le composeur téléphonique
        btnCall.setOnClickListener(v -> {
            Intent call = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + NUMERO));
            startActivity(call);
        });
    }
}
