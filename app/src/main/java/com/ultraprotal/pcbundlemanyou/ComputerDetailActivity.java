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
 * Detail page for the "Computer" module.
 */
public class ComputerDetailActivity extends AppCompatActivity {

    private ImageView imgComputer;
    private TextView tvComputerTitle;
    private Button btnShareComputer;
    private Button btnCheckKnowledgeComputer;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_computer);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Computer");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        imgComputer = findViewById(R.id.imgComputer);
        tvComputerTitle = findViewById(R.id.tvComputerTitle);
        btnShareComputer = findViewById(R.id.btnShareComputer);
        btnCheckKnowledgeComputer = findViewById(R.id.btnCheckKnowledgeComputer);
        tvComputerTitle.setText("Computer");
    }

    private void wireShare() {
        btnShareComputer.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Computers");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledgeComputer.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "pcbundle");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Computers:\n"
                + "• Electronic devices that process data and power the digital world\n"
                + "• Structure: CPU, RAM, storage, motherboard, power supply, input/output devices\n"
                + "• Types: Desktop, Laptop, Tablet, Server, Supercomputer, Embedded\n"
                + "• Fun fact: ENIAC, the first general-purpose computer, weighed 27 tons!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}