package com.ultraprotal.pcbundlemanyou;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Detail page for the "Keyboard" module.
 */
public class KeyboardDetailActivity extends AppCompatActivity {

    private ImageView imgKeyboard;
    private TextView tvKeyboardTitle;
    private Button btnShareKeyboard;
    private Button btnCheckKnowledgeKeyboard;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keyboard);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Keyboard");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        imgKeyboard = findViewById(R.id.imgKeyboard);
        tvKeyboardTitle = findViewById(R.id.tvKeyboardTitle);
        btnShareKeyboard = findViewById(R.id.btnShareKeyboard);
        btnCheckKnowledgeKeyboard = findViewById(R.id.btnCheckKnowledgeKeyboard);
        tvKeyboardTitle.setText("Keyboard");
    }

    private void wireShare() {
        btnShareKeyboard.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Keyboards");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledgeKeyboard.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "keyboard");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Keyboards:\n"
                + "• Input devices with keys for entering text, numbers, and commands\n"
                + "• Structure: keycaps, switches, PCB, case, controller\n"
                + "• Types: mechanical, membrane, wireless, ergonomic, virtual\n"
                + "• Fun fact: The QWERTY layout is more than 150 years old!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}