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
 * Detail page for the "Monitor" module.
 */
public class MonitorDetailActivity extends AppCompatActivity {

    private ImageView imgMonitor;
    private TextView tvMonitorTitle;
    private Button btnShareMonitor;
    private Button btnCheckKnowledgeMonitor;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monitor);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Monitor");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        imgMonitor = findViewById(R.id.imgMonitor);
        tvMonitorTitle = findViewById(R.id.tvMonitorTitle);
        btnShareMonitor = findViewById(R.id.btnShareMonitor);
        btnCheckKnowledgeMonitor = findViewById(R.id.btnCheckKnowledgeMonitor);
        tvMonitorTitle.setText("Monitor");
    }

    private void wireShare() {
        btnShareMonitor.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Monitors");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledgeMonitor.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "monitor");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Monitors:\n"
                + "• Output devices that display information visually\n"
                + "• Structure: screen panel, bezel, stand, ports, power supply\n"
                + "• Types: LCD, LED, OLED, CRT, Touchscreen\n"
                + "• Fun fact: Some monitors now have refresh rates over 360Hz for gaming!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}