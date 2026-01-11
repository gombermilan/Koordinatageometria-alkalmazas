package com.example.gomber_koordinatageometria;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText x1Input, y1Input, x2Input, y2Input;
    Button distanceBtn, midpointBtn;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        x1Input = findViewById(R.id.x1);
        y1Input = findViewById(R.id.y1);
        x2Input = findViewById(R.id.x2);
        y2Input = findViewById(R.id.y2);

        distanceBtn = findViewById(R.id.distanceBtn);
        midpointBtn = findViewById(R.id.midpointBtn);
        resultText = findViewById(R.id.result);

        distanceBtn.setOnClickListener(v -> calculateDistance());
        midpointBtn.setOnClickListener(v -> calculateMidpoint());
    }

    private void calculateDistance() {
        double x1 = Double.parseDouble(x1Input.getText().toString());
        double y1 = Double.parseDouble(y1Input.getText().toString());
        double x2 = Double.parseDouble(x2Input.getText().toString());
        double y2 = Double.parseDouble(y2Input.getText().toString());

        double dx = x2 - x1;
        double dy = y2 - y1;
        double distance = Math.sqrt(dx * dx + dy * dy);

        resultText.setText("Távolság: " + String.format("%.2f", distance));
    }

    private void calculateMidpoint() {
        double x1 = Double.parseDouble(x1Input.getText().toString());
        double y1 = Double.parseDouble(y1Input.getText().toString());
        double x2 = Double.parseDouble(x2Input.getText().toString());
        double y2 = Double.parseDouble(y2Input.getText().toString());

        double mx = (x1 + x2) / 2;
        double my = (y1 + y2) / 2;

        resultText.setText("Felezőpont: (" + mx + ", " + my + ")");
    }
}
