package com.ultraprotal.pcbundlemanyou;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnowledgeCheckActivity extends AppCompatActivity {
    private TextView tvKnowledgeProgress, tvKnowledgeQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextKnowledge;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int selectedOption = -1;
    private int displayedCorrectIndex = -1;
    private String topic = "";

    public static class Question {
        String question;
        String[] options;
        int correctIndex;
        public Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knowledge_check);

        tvKnowledgeProgress = findViewById(R.id.tvKnowledgeProgress);
        tvKnowledgeQuestion = findViewById(R.id.tvKnowledgeQuestion);

        cardOptions[0] = findViewById(R.id.cardKOption1);
        cardOptions[1] = findViewById(R.id.cardKOption2);
        cardOptions[2] = findViewById(R.id.cardKOption3);
        cardOptions[3] = findViewById(R.id.cardKOption4);

        tvOptions[0] = findViewById(R.id.tvKOption1);
        tvOptions[1] = findViewById(R.id.tvKOption2);
        tvOptions[2] = findViewById(R.id.tvKOption3);
        tvOptions[3] = findViewById(R.id.tvKOption4);

        btnNextKnowledge = findViewById(R.id.btnNextKnowledge);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "pcbundle"; // fallback topic

        questions = getQuestionsForTopic(topic);
        Collections.shuffle(questions);
        if (questions.size() > 4) questions = questions.subList(0, 4);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            cardOptions[i].setOnClickListener(v -> selectOption(idx));
        }

        btnNextKnowledge.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) correctAnswers++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResult();
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        tvKnowledgeProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvKnowledgeQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) displayedCorrectIndex = i;
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00"));
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResult() {
        int percent = (int) (correctAnswers * 100.0 / questions.size());
        String topicLabel = getTopicLabel(topic);
        new AlertDialog.Builder(this)
                .setTitle("Result")
                .setMessage("You scored " + correctAnswers + "/" + questions.size() + "\n"
                        + "Your knowledge is " + percent + "% on " + topicLabel + ".")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }

    private String getTopicLabel(String topic) {
        switch (topic.toLowerCase()) {
            case "monitor": return "Monitor";
            case "cpu": return "CPU";
            case "mouse": return "Mouse";
            case "keyboard": return "Keyboard";
            case "pcbundle":
            default: return "PC Bundle";
        }
    }

    private List<Question> getQuestionsForTopic(String topic) {
        List<Question> list = new ArrayList<>();
        switch (topic.toLowerCase()) {
            case "monitor":
                list.add(new Question("What is the main function of a monitor?",
                        new String[]{"Display output", "Process data", "Input commands", "Print documents"}, 0));
                list.add(new Question("Which technology is most common in modern monitors?",
                        new String[]{"LCD/LED", "CRT", "Plasma", "OLED"}, 0));
                list.add(new Question("What port is commonly used for video output to monitors?",
                        new String[]{"HDMI", "Ethernet", "Audio Jack", "RJ45"}, 0));
                list.add(new Question("Which of these is a monitor specification?",
                        new String[]{"Resolution", "Clock speed", "RAM size", "Hard disk capacity"}, 0));
                list.add(new Question("What does a higher refresh rate in a monitor provide?",
                        new String[]{"Smoother motion", "Louder sound", "Faster printing", "More storage"}, 0));
                break;
            case "cpu":
                list.add(new Question("What does CPU stand for?",
                        new String[]{"Central Processing Unit", "Computer Peripheral Unit", "Central Peripheral Utility", "Computer Processing Utility"}, 0));
                list.add(new Question("Which part of the computer is the 'brain'?",
                        new String[]{"CPU", "Monitor", "Mouse", "Keyboard"}, 0));
                list.add(new Question("Which unit processes instructions in a computer?",
                        new String[]{"CPU", "GPU", "RAM", "SSD"}, 0));
                list.add(new Question("What is not a type of CPU?",
                        new String[]{"LCD", "Dual-core", "Quad-core", "Octa-core"}, 0));
                break;
            case "mouse":
                list.add(new Question("What is the main use of a mouse?",
                        new String[]{"Pointing and clicking", "Typing", "Printing", "Displaying videos"}, 0));
                list.add(new Question("Which of these is a common type of mouse?",
                        new String[]{"Optical", "Mechanical keyboard", "Laser printer", "CRT monitor"}, 0));
                list.add(new Question("Which button is usually used for selecting items?",
                        new String[]{"Left button", "Right button", "Scroll wheel", "Power button"}, 0));
                list.add(new Question("Which device replaced the ball mouse in popularity?",
                        new String[]{"Optical mouse", "Touchpad", "Joystick", "Trackball"}, 0));
                break;
            case "keyboard":
                list.add(new Question("What is the primary function of a keyboard?",
                        new String[]{"Input text/data", "Display images", "Move the cursor", "Print documents"}, 0));
                list.add(new Question("Which key is used to remove characters to the left of the cursor?",
                        new String[]{"Backspace", "Enter", "Tab", "Shift"}, 0));
                list.add(new Question("What type of keyboard provides tactile feedback?",
                        new String[]{"Mechanical", "Membrane", "Virtual", "Laser"}, 0));
                list.add(new Question("Which key is commonly used to confirm a command?",
                        new String[]{"Enter", "Esc", "Ctrl", "Alt"}, 0));
                break;
            case "pcbundle":
            default:
                list.add(new Question("Which device is responsible for processing all instructions in a PC bundle?",
                        new String[]{"CPU", "Monitor", "Mouse", "Keyboard"}, 0));
                list.add(new Question("Which component is primarily used to display the output from a computer?",
                        new String[]{"Monitor", "CPU", "Mouse", "Keyboard"}, 0));
                list.add(new Question("Which device is mainly used to move a pointer and select items on the screen?",
                        new String[]{"Mouse", "Monitor", "CPU", "Speaker"}, 0));
                list.add(new Question("What is the main function of a keyboard in a computer system?",
                        new String[]{"Input text and commands", "Display graphics", "Process information", "Move the cursor"}, 0));
                list.add(new Question("Which of these is not an input device?",
                        new String[]{"Monitor", "Mouse", "Keyboard", "Microphone"}, 0));
                break;
        }
        return list;
    }
}