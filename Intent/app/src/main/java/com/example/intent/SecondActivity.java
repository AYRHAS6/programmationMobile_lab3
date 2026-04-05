package com.example.intent;

import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;

public class SecondActivity extends AppCompatActivity {
    private TextView recapitulatif;
    private Button btnBack;
    private Button btnPartager;
    private String resume;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        recapitulatif = findViewById(R.id.recapitulatif);
        btnBack = findViewById(R.id.btnBack);
        btnPartager=findViewById(R.id.btnPartager);
        //  Récupérer l'Intent qui a lancé cet écran
        Intent i = getIntent();

        //  Extraire les données envoyées depuis MainActivity
        String nom     = i.getStringExtra("nom");
        String email   = i.getStringExtra("email");
        String phone   = i.getStringExtra("phone");
        String address = i.getStringExtra("address");
        String ville   = i.getStringExtra("city");

        //  Construire un texte formaté
         resume = "Nom : " + safe(nom) +
                "\nEmail : " + safe(email) +
                "\nPhone : " + safe(phone) +
                "\nAdresse : " + safe(address) +
                "\nVille : " + safe(ville);

        //  Afficher le récapitulatif
        recapitulatif.setText(resume);

        //  Bouton Retour : fermer cet écran et revenir au précédent
        btnBack.setOnClickListener(v -> finish());
        //Bouton Partager
        btnPartager.setOnClickListener(v -> partagerRecapitulatif());
    }

    //  Partager le récapitulatif
    private void partagerRecapitulatif() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Récapitulatif de mes informations");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resume);

        // Créer un sélecteur pour que l'utilisateur choisisse l'app
        startActivity(Intent.createChooser(shareIntent, "Partager via"));
    }

    // si une valeur est null/vide, retourner "—"
    private String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
    }
}