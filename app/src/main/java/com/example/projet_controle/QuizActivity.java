package com.example.projet_controle;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class QuizActivity extends AppCompatActivity {

    TextView questionText, timerText;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button nextButton, hintButton;
    CircleImageView questionImage;

    int currentQuestionIndex = 0;
    int score = 0;

    int hintUsed = 0;
    final int MAX_HINTS = 2;

    List<Question> questionList;
    CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);
        questionImage = findViewById(R.id.questionImage);
        timerText = findViewById(R.id.timerText);
        hintButton = findViewById(R.id.hintButton); // Nouveau bouton pour les indices

        // Crée les questions
        questionList = new ArrayList<>();
        questionList.add(new Question("Quelle est la capitale de l'Australie ?", new String[]{"Sydney", "Melbourne", "Canberra", "Brisbane"}, "Canberra", R.drawable.profil));
        questionList.add(new Question("Combien y a-t-il de continents ?", new String[]{"5", "6", "7", "8"}, "7", R.drawable.quiz));
        questionList.add(new Question("La Tour Eiffel se trouve à ?", new String[]{"Rome", "Paris", "Londres", "Madrid"}, "Paris", R.drawable.quiz3));
        questionList.add(new Question("Qui a peint La Joconde ?", new String[]{"Picasso", "Michel-Ange", "Van Gogh", "Léonard de Vinci"}, "Léonard de Vinci", R.drawable.quiz5));
        questionList.add(new Question("Quel est l’élément chimique H2O ?", new String[]{"Oxygène", "Hydrogène", "Eau", "Helium"}, "Eau", R.drawable.telechargement));

        showQuestion();

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = optionsGroup.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(getApplicationContext(), "Veuillez choisir une réponse", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton selected = findViewById(selectedId);
                String answer = selected.getText().toString();

                if (answer.equals(questionList.get(currentQuestionIndex).correctAnswer)) {
                    score++;
                }

                currentQuestionIndex++;
                if (currentQuestionIndex < questionList.size()) {
                    showQuestion();
                } else {
                    Intent intent = new Intent(QuizActivity.this, activity_score.class);
                    intent.putExtra("score", score);
                    intent.putExtra("total", questionList.size());
                    startActivity(intent);
                    finish();
                }
            }
        });

        hintButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (hintUsed < MAX_HINTS) {
                    String hint = "Indice : La bonne réponse est \"" + questionList.get(currentQuestionIndex).correctAnswer + "\"";
                    Toast.makeText(getApplicationContext(), hint, Toast.LENGTH_LONG).show();
                    hintUsed++;

                    if (hintUsed == MAX_HINTS) {
                        hintButton.setEnabled(false);
                        hintButton.setAlpha(0.5f); // Rend visuellement désactivé
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Vous avez utilisé tous vos indices", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void showQuestion() {
        optionsGroup.clearCheck();

        Question q = questionList.get(currentQuestionIndex);
        questionText.setText(q.questionText);
        option1.setText(q.options[0]);
        option2.setText(q.options[1]);
        option3.setText(q.options[2]);
        option4.setText(q.options[3]);
        questionImage.setImageResource(q.imageResId);

        startTimer();
    }

    private void startTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000);
                timerText.setText("Temps restant : " + seconds + "s");
            }

            @Override
            public void onFinish() {
                timerText.setText("Temps écoulé !");
                nextButton.performClick();
            }
        }.start();
    }

    static class Question {
        String questionText;
        String[] options;
        String correctAnswer;
        int imageResId;

        Question(String questionText, String[] options, String correctAnswer, int imageResId) {
            this.questionText = questionText;
            this.options = options;
            this.correctAnswer = correctAnswer;
            this.imageResId = imageResId;
        }
    }
}
