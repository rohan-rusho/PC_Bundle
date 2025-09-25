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
 * Detail page for the "CPU" module.
 */
public class CPUDetailActivity extends AppCompatActivity {

    private ImageView imgCPU;
    private TextView tvCPUTitle;
    private Button btnShareCPU;
    private Button btnCheckKnowledgeCPU;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cpu);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("CPU");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        imgCPU = findViewById(R.id.imgCPU);
        tvCPUTitle = findViewById(R.id.tvCPUTitle);
        btnShareCPU = findViewById(R.id.btnShareCPU);
        btnCheckKnowledgeCPU = findViewById(R.id.btnCheckKnowledgeCPU);
        tvCPUTitle.setText("CPU");
    }

    private void wireShare() {
        btnShareCPU.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About CPUs");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledgeCPU.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "cpu");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about CPUs (Central Processing Units):\n"
                + "• The 'brain' of the computer, executing all instructions\n"
                + "• Structure: Control Unit, ALU, Registers, Cache, Clock, I/O interfaces\n"
                + "• Types: Desktop, Mobile, Server, Embedded, Multi-core\n"
                + "• Fun fact: The first CPU, Intel 4004, was released in 1971!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}