package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Quiz3 extends AppCompatActivity {
    Button bfinish;
    RadioGroup rg;
    RadioButton rb;
    int score = 0;
    String bonneReponse = "NiKola Tesla";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz3);

        // Récupérer le score précédent
        score = getIntent().getIntExtra("score", 0);

        rg = findViewById(R.id.radioGroup);
        bfinish = findViewById(R.id.button3);

        bfinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = rg.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(getApplicationContext(), "Veuillez choisir une réponse", Toast.LENGTH_SHORT).show();
                } else {
                    rb = findViewById(selectedId);
                    if (rb.getText().toString().equals(bonneReponse)) {
                        score++;
                    }

                    // Afficher les résultats (à adapter selon ta logique)
                    Intent i = new Intent(Quiz3.this, Quiz4.class);
                    i.putExtra("score", score);
                    startActivity(i);
                    finish(); // facultatif
                }
            }
        });
    }
}
