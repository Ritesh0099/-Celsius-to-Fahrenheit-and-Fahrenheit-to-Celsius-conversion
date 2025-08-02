package com.ritesh.celsiustofahrenheitconversion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText inputTemp;
    Button btnToFahrenheit, btnToCelsius;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        inputTemp = findViewById(R.id.inputTemp);
        btnToFahrenheit = findViewById(R.id.btnToFahrenheit);
        btnToCelsius = findViewById(R.id.btnToCelsius);
        resultText = findViewById(R.id.resultText);

        btnToFahrenheit.setOnClickListener(v -> {
            String input = inputTemp.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a temperature", Toast.LENGTH_SHORT).show();
                return;
            }

            double celsius = Double.parseDouble(input);
            double fahrenheit = (celsius * 9 / 5) + 32;
            resultText.setText(String.format("Fahrenheit: %.2f °F", fahrenheit));
        });

        btnToCelsius.setOnClickListener(v -> {
            String input = inputTemp.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a temperature", Toast.LENGTH_SHORT).show();
                return;
            }

            double fahrenheit = Double.parseDouble(input);
            double celsius = (fahrenheit - 32) * 5 / 9;
            resultText.setText(String.format("Celsius: %.2f °C", celsius));
        });
    }
}
