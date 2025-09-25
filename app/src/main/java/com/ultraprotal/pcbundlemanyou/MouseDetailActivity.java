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
 * Detail page for the "Mouse" module.
 */
public class MouseDetailActivity extends AppCompatActivity {

    private ImageView imgMouse;
    private TextView tvMouseTitle;
    private Button btnShareMouse;
    private Button btnCheckKnowledgeMouse;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mouse);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Mouse");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        imgMouse = findViewById(R.id.imgMouse);
        tvMouseTitle = findViewById(R.id.tvMouseTitle);
        btnShareMouse = findViewById(R.id.btnShareMouse);
        btnCheckKnowledgeMouse = findViewById(R.id.btnCheckKnowledgeMouse);
        tvMouseTitle.setText("Mouse");
    }

    private void wireShare() {
        btnShareMouse.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Mice");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledgeMouse.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "mouse");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Mice (computer mice):\n"
                + "• Pointing devices for navigating and interacting with computers\n"
                + "• Structure: buttons, scroll wheel, body, sensor, receiver\n"
                + "• Types: mechanical, optical, laser, wireless, trackball\n"
                + "• Fun fact: The first computer mouse was made of wood!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}