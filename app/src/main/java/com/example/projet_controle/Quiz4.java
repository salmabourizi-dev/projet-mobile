package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Quiz4 extends AppCompatActivity {

    Button bSuivant;
    RadioGroup radioGroup;
    RadioButton selectedRadioButton;
    int score = 0;
    String bonneReponse = "30"; // Exemple : fleuve le plus long du monde

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz4);

        // Récupérer le score depuis Quiz3
        score = getIntent().getIntExtra("score", 0);

        radioGroup = findViewById(R.id.radioGroup);
        bSuivant = findViewById(R.id.button4);

        bSuivant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroup.getCheckedRadioButtonId();

                if (selectedId == -1) {
                    Toast.makeText(getApplicationContext(), "Veuillez sélectionner une réponse", Toast.LENGTH_SHORT).show();
                } else {
                    selectedRadioButton = findViewById(selectedId);
                    if (selectedRadioButton.getText().toString().equalsIgnoreCase(bonneReponse)) {
                        score++;
                    }

                    // Passer au résultat ou à une autre activité
                    Intent intent = new Intent(Quiz4.this, Quiz5.class);
                    intent.putExtra("score", score);
                    startActivity(intent);
                    finish(); // Fermer cette activité
                }
            }
        });
    }
}
