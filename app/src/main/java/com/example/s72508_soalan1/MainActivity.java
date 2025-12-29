package com.example.s72508_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    private EditText editTextBillAmount;
    private RadioGroup radioGroupTip;
    private Button buttonCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editTextBillAmount = findViewById(R.id.editTextBillAmount);
        radioGroupTip = findViewById(R.id.radioGroupTip);
        buttonCalculate = findViewById(R.id.buttonCalculate);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTip();
            }
        });
    }

    private void calculateTip() {
        String billAmountStr = editTextBillAmount.getText().toString();
        if (billAmountStr.isEmpty()) {
            Toast.makeText(this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        double billAmount;
        try {
            billAmount = Double.parseDouble(billAmountStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid bill amount", Toast.LENGTH_SHORT).show();
            return;
        }

        if (billAmount <= 0) {
            Toast.makeText(this, "Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedTipId = radioGroupTip.getCheckedRadioButtonId();

        if (selectedTipId == -1) {
            Toast.makeText(this, "A tip percentage must be selected", Toast.LENGTH_SHORT).show();
            return;
        }

        double tipPercent = 0.0;
        RadioButton selectedRadioButton = findViewById(selectedTipId);
        if (selectedRadioButton.getId() == R.id.radioButton5) {
            tipPercent = 5.0;
        } else if (selectedRadioButton.getId() == R.id.radioButton10) {
            tipPercent = 10.0;
        } else if (selectedRadioButton.getId() == R.id.radioButton15) {
            tipPercent = 15.0;
        }

        double tipAmount = billAmount * (tipPercent / 100.0);

        DecimalFormat df = new DecimalFormat("0.00");
        String formattedTip = df.format(tipAmount);

        String toastMessage = "Tip Amount: RM" + formattedTip;
        Toast.makeText(this, toastMessage, Toast.LENGTH_LONG).show();
    }
}

