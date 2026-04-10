package com.aqsa.currencyconverterapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText amount;
    Button btnP, btnU;
    TextView result;

    double RATE = 280.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        amount = findViewById(R.id.txtAmount);
        btnP = findViewById(R.id.btnPKR);
        btnU = findViewById(R.id.btnPKR);
        result = findViewById(R.id.textViewResult);

        btnP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = amount.getText().toString();

                if (!TextUtils.isEmpty(input)) {
                    try {
                        double usd = Double.parseDouble(input);
                        double pkr = usd * RATE;
                        result.setText(String.format("%.2f USD = %.2f PKR", usd, pkr));
                    } catch (NumberFormatException e) {
                        result.setText("Invalid number format");
                    }
                } else {
                    result.setText("Please Enter an Amount");
                }
            }
        });

        btnU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = amount.getText().toString();

                if (!TextUtils.isEmpty(input)) {
                    try {
                        double pkr = Double.parseDouble(input);
                        double usd = pkr / RATE;
                        result.setText(String.format("%.2f PKR = %.2f USD", pkr, usd));
                    } catch (NumberFormatException e) {
                        result.setText("Invalid number format");
                    }
                } else {
                    result.setText("Please Enter an Amount");
                }
            }
        });
    }
}
