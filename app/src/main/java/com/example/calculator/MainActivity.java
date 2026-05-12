package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etNumber1, etNumber2;
    private TextView tvResult;
    private Button btnAdd, btnSubtract, btnMultiply, btnDivide, btnClear;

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

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        btnClear = findViewById(R.id.btnClear);
    }

    private void setupClickListeners() {
        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSubtract.setOnClickListener(v -> calculate("-"));
        btnMultiply.setOnClickListener(v -> calculate("*"));
        btnDivide.setOnClickListener(v -> calculate("/"));
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculate(String operation) {
        String num1Str = etNumber1.getText().toString().trim();
        String num2Str = etNumber2.getText().toString().trim();

        if (num1Str.isEmpty()) {
            tvResult.setText(getString(R.string.error_empty_number1));
            etNumber1.requestFocus();
            etNumber1.selectAll();
            return;
        }

        if (num2Str.isEmpty()) {
            tvResult.setText(getString(R.string.error_empty_number2));
            etNumber2.requestFocus();
            etNumber2.selectAll();
            return;
        }

        try {
            double number1 = Double.parseDouble(num1Str);
            double number2 = Double.parseDouble(num2Str);
            double result = 0;
            String operator = "";

            switch (operation) {
                case "+":
                    result = number1 + number2;
                    operator = getString(R.string.add_operator);
                    break;
                case "-":
                    result = number1 - number2;
                    operator = getString(R.string.subtract_operator);
                    break;
                case "*":
                    result = number1 * number2;
                    operator = getString(R.string.multiply_operator);
                    break;
                case "/":
                    if (number2 == 0) {
                        tvResult.setText(getString(R.string.error_division_by_zero));
                        return;
                    }
                    result = number1 / number2;
                    operator = getString(R.string.divide_operator);
                    break;
            }

            displayResult(number1, number2, operator, result);

        } catch (NumberFormatException e) {
            tvResult.setText(getString(R.string.error_invalid_number));
        }
    }

    private void displayResult(double num1, double num2, String operator, double result) {
        String resultText = String.format(Locale.US,
                getString(R.string.result_format_decimal),
                formatNumber(num1), operator, formatNumber(num2), formatNumber(result));

        tvResult.setText(resultText);
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.format(Locale.US, "%.0f", number);
        } else {
            return String.format(Locale.US, "%.2f", number);
        }
    }

    private void clearAll() {
        etNumber1.setText("");
        etNumber2.setText("");
        tvResult.setText(getString(R.string.result_label));
        etNumber1.requestFocus();
    }
}