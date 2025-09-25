package com.ultraprotal.pcbundlemanyou;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private CardView cardComputer, cardMonitor, cardCPU, cardMouse, cardKeyboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize card views
        cardComputer = findViewById(R.id.cardComputer);
        cardMonitor = findViewById(R.id.cardMonitor);
        cardCPU = findViewById(R.id.cardCPU);
        cardMouse = findViewById(R.id.cardMouse);
        cardKeyboard = findViewById(R.id.cardKeyboard);

        // Set click listeners for each card
        cardComputer.setOnClickListener(v ->
                startActivity(new Intent(this, ComputerDetailActivity.class)));

        cardMonitor.setOnClickListener(v ->
                startActivity(new Intent(this, MonitorDetailActivity.class)));

        cardCPU.setOnClickListener(v ->
                startActivity(new Intent(this, CPUDetailActivity.class)));

        cardMouse.setOnClickListener(v ->
                startActivity(new Intent(this, MouseDetailActivity.class)));

        cardKeyboard.setOnClickListener(v ->
                startActivity(new Intent(this, KeyboardDetailActivity.class)));
    }
}