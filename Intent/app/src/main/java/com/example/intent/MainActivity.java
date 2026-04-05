package com.example.intent;

import android.os.Bundle;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {


    private EditText nom, mail, phone, address, city;

    private Button btnValider;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //  Récupérer les vues par leurs ids
        nom     = findViewById(R.id.nomPrenom);
        mail   = findViewById(R.id.mail);
        phone   = findViewById(R.id.telephone);
        address = findViewById(R.id.address);
        city   = findViewById(R.id.city);
        btnValider = findViewById(R.id.btnValider);

        //  Écouter le clic sur Envoyer
        btnValider.setOnClickListener(v -> {
            //  Lire le texte des champs
            String sNom     = nom.getText().toString().trim();
            String sMail   = mail.getText().toString().trim();
            String sPhone   = phone.getText().toString().trim();
            String sAddress = address.getText().toString().trim();
            String sCity   = city.getText().toString().trim();

            //  Validation des champs obligatoires : nom et email
            if (sNom.isEmpty() || sMail.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir les champs: Nom et Email .", Toast.LENGTH_SHORT).show();
                return; // stoppe l'envoi
            }

            //  Validation du format de l'email
            if (!Patterns.EMAIL_ADDRESS.matcher(sMail).matches()) {
                Toast.makeText(this, "Email invalide.", Toast.LENGTH_SHORT).show();
                return; // stoppe l'envoi si email invalide
            }

            //  Construire un Intent explicite vers le deuxieme écran
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);

            //  Passer les données avec des « extras » (clé/valeur)
            intent.putExtra("nom", sNom);
            intent.putExtra("email", sMail);
            intent.putExtra("phone", sPhone);
            intent.putExtra("address", sAddress);
            intent.putExtra("city", sCity);

            //  Démarrer l'activité de récapitulatif
            startActivity(intent);
        });

    }

    // Réinitialiser le formulaire au retour
    @Override
    protected void onResume() {
        super.onResume();
        // Vider tous les champs quand on clique sur le btn de retour
        nom.setText("");
        mail.setText("");
        phone.setText("");
        address.setText("");
        city.setText("");
    }
}