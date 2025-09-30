package com.example.projet_controle;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.Query;

public class LeaderboardActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private TextView leaderboardTextView;
    private StringBuilder leaderboard;

    TextView personalScoreTextView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboardactivity); // Assure-toi que ton layout contient un TextView
     int score=getIntent().getIntExtra("Score:",0);
        fetchLeaderboard();
//    personalScoreTextView=findViewById(R.id.personalScoreTextView);
//    personalScoreTextView.setText("Ton score:"+ score);

    }
    public void fetchLeaderboard() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Réinitialise le StringBuilder pour éviter l'ajout de scores multiples
        StringBuilder leaderboard = new StringBuilder();

        // Récupère les scores en les triant par score décroissant
        db.collection("scores")
                .orderBy("score", Query.Direction.DESCENDING)
                .limit(10)  // Limite le classement aux 10 meilleurs scores
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        QuerySnapshot querySnapshot = task.getResult();

                        // Pour chaque score, récupérer le userId et le nom d'utilisateur
                        for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                            String userId = document.getString("userId");
                            int score = document.getLong("score").intValue();

                            // Récupérer le nom d'utilisateur à partir de la collection "users"
                            db.collection("users").document(userId)
                                    .get()
                                    .addOnCompleteListener(userTask -> {
                                        if (userTask.isSuccessful()) {
                                            DocumentSnapshot userDocument = userTask.getResult();
                                            String userName = userDocument.getString("username");

                                            // Ajouter le nom d'utilisateur et le score dans le classement
                                            leaderboard.append(userName).append(": ").append(score).append("\n");

                                            // Mettre à jour le TextView après avoir récupéré tous les utilisateurs
                                            TextView leaderboardTextView = findViewById(R.id.leaderboardTextView);
                                            leaderboardTextView.setText(leaderboard.toString());
                                        } else {
                                            Log.e("Leaderboard", "Erreur lors de la récupération des informations de l'utilisateur", userTask.getException());
                                        }
                                    });
                        }
                    } else {
                        Log.e("Leaderboard", "Erreur lors de la récupération du classement", task.getException());
                    }
                });
    }

}
