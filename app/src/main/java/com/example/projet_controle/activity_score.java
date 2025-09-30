package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class activity_score extends AppCompatActivity {

    Button bLogout, bTryAgain, bLeaderboard;
    TextView scoreTextView;
    ProgressBar pb;
    int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_score);

        // Lier les éléments du layout
        scoreTextView = findViewById(R.id.textView3);
        pb = findViewById(R.id.progressBar);
        bLogout = findViewById(R.id.button2);
        bTryAgain = findViewById(R.id.button3);
        bLeaderboard = findViewById(R.id.bleaderboard); // Ajout d'un bouton leaderboard (ID à ajouter dans XML)

        // Récupérer le score envoyé depuis l'activité précédente
        Intent i = getIntent();
        score = i.getIntExtra("score", 0);

        int percentage = (score * 100) / 5;

        scoreTextView.setText("Votre score final est : " + percentage + " %");
        pb.setMax(100);
        pb.setProgress(percentage);

        addScoreToFirestore("quizId_example", score);

        bLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(activity_score.this, "Déconnexion...", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(activity_score.this, MainActivity.class));
                finish();
            }
        });

        bTryAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_score.this, Quiz1.class));
                finish();
            }
        });

        bLeaderboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent leaderboardIntent = new Intent(activity_score.this, LeaderboardActivity.class);
                leaderboardIntent.putExtra("score",score);
                startActivity(leaderboardIntent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void addScoreToFirestore(String quizId, int score) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        Map<String, Object> scoreData = new HashMap<>();
        scoreData.put("userId", userId);
        scoreData.put("score", score);
        scoreData.put("quizId", quizId);
        scoreData.put("timestamp", FieldValue.serverTimestamp());

        db.collection("scores")
                .whereEqualTo("userId", userId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        if (!task.getResult().isEmpty()) {
                            for (DocumentSnapshot document : task.getResult()) {
                                String documentId = document.getId();
                                db.collection("scores")
                                        .document(documentId)
                                        .update("score", score, "timestamp", FieldValue.serverTimestamp())
                                        .addOnSuccessListener(aVoid -> Log.d("Score", "Score mis à jour avec succès !"))
                                        .addOnFailureListener(e -> Log.e("Score", "Erreur lors de la mise à jour du score", e));
                            }
                        } else {
                            db.collection("scores")
                                    .add(scoreData)
                                    .addOnSuccessListener(documentReference -> {
                                        Log.d("Score", "Score ajouté avec succès !");
                                    })
                                    .addOnFailureListener(e -> {
                                        Log.e("Score", "Erreur lors de l'ajout du score", e);
                                    });
                        }
                    } else {
                        Log.e("Score", "Erreur lors de la récupération du score", task.getException());
                    }
                });
    }
}



