package com.peremptions.gestion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {

EditText produit, date;
LinearLayout liste;
ArrayList<String> produits = new ArrayList<>();

@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    LinearLayout page = new LinearLayout(this);
    page.setOrientation(LinearLayout.VERTICAL);
    page.setPadding(25, 35, 25, 25);
    page.setBackgroundColor(Color.WHITE);

    TextView titre = new TextView(this);
    titre.setText("GESTION DES PÉREMPTIONS");
    titre.setTextSize(23);
    titre.setTextColor(Color.rgb(20, 100, 60));
    titre.setGravity(Gravity.CENTER);
    page.addView(titre);

    produit = new EditText(this);
    produit.setHint("Nom du produit");
    page.addView(produit);

    date = new EditText(this);
    date.setHint("Date de péremption (JJ/MM/AAAA)");
    page.addView(date);

    Button ajouter = new Button(this);
    ajouter.setText("AJOUTER UN PRODUIT");
    page.addView(ajouter);

    liste = new LinearLayout(this);
    liste.setOrientation(LinearLayout.VERTICAL);
    page.addView(liste);

    ajouter.setOnClickListener(v -> {
        String nom = produit.getText().toString().trim();
        String expiration = date.getText().toString().trim();

        if (nom.isEmpty() || expiration.isEmpty()) {
            Toast.makeText(this, "Remplissez les deux champs", Toast.LENGTH_SHORT).show();
            return;
        }

        TextView ligne = new TextView(this);
        ligne.setText(nom + " - Péremption : " + expiration);
        ligne.setTextSize(16);
        ligne.setPadding(10, 15, 10, 15);
        liste.addView(ligne);

        produit.setText("");
        date.setText("");
    });

    setContentView(page);
}

                     }
