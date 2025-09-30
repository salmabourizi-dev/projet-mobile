package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Quiz5 extends AppCompatActivity {

    Button bTerminer;
    RadioGroup radioGroup;
    RadioButton selectedRadioButton;
    int score = 0;
    String bonneReponse = "Amazone"; // Exemple de bonne réponse pour Quiz5

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz5);

        score = getIntent().getIntExtra("score", 0);

        radioGroup = findViewById(R.id.radioGroup);
        bTerminer = findViewById(R.id.button5);

        bTerminer.setOnClickListener(new View.OnClickListener() {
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

                    // Aller à l'activité de résultats
                    Intent intent = new Intent(Quiz5.this, activity_score.class);
                    intent.putExtra("score", score);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
}
