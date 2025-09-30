package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Quiz2 extends AppCompatActivity {

    Button bnext;
    RadioGroup rg;
    RadioButton rb;
    int score = 0;
    String bonneReponse = "Mandarin"; // Réponse correcte

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz2);

        rg = findViewById(R.id.radioGroup);
        bnext = findViewById(R.id.button3);

        // Récupérer le score de Quiz1
        Intent intent = getIntent();
        score = intent.getIntExtra("score", 0);

        bnext.setOnClickListener(new View.OnClickListener() {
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

                    // Aller vers Quiz3
                    Intent i = new Intent(Quiz2.this, Quiz3.class); // Crée Quiz3 plus tard
                    i.putExtra("score", score);
                    startActivity(i);
                }
            }
        });
    }
}
