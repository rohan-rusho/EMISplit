package com.ratnakardwivedi1071994.shayriapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputEMI, inputMonthsPaid, inputTotalMonths;
    private AppCompatButton btnCalculateEMISplit, btnCopyEMIResult, btnShareEMIResult, btnResetEMI;
    private CardView resultCardEMISplit;
    private TextView textEMIResult;

    private String emiResult = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputEMI = findViewById(R.id.inputEMI);
        inputMonthsPaid = findViewById(R.id.inputMonthsPaid);
        inputTotalMonths = findViewById(R.id.inputTotalMonths);
        btnCalculateEMISplit = findViewById(R.id.btnCalculateEMISplit);
        btnCopyEMIResult = findViewById(R.id.btnCopyEMIResult);
        btnShareEMIResult = findViewById(R.id.btnShareEMIResult);
        btnResetEMI = findViewById(R.id.btnResetEMI);
        resultCardEMISplit = findViewById(R.id.resultCardEMISplit);
        textEMIResult = findViewById(R.id.textEMIResult);

        btnCalculateEMISplit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateEMISplit();
            }
        });

        btnCopyEMIResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShareEMIResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnResetEMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateEMISplit() {
        String emiStr = inputEMI.getText().toString().trim();
        String monthsPaidStr = inputMonthsPaid.getText().toString().trim();
        String totalMonthsStr = inputTotalMonths.getText().toString().trim();
        if (TextUtils.isEmpty(emiStr) || TextUtils.isEmpty(monthsPaidStr) || TextUtils.isEmpty(totalMonthsStr)) {
            Toast.makeText(this, "Enter all values!", Toast.LENGTH_SHORT).show();
            return;
        }
        double emi;
        int monthsPaid, totalMonths;
        try {
            emi = Double.parseDouble(emiStr);
            monthsPaid = Integer.parseInt(monthsPaidStr);
            totalMonths = Integer.parseInt(totalMonthsStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number(s)!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (emi <= 0 || monthsPaid < 0 || totalMonths <= 0) {
            Toast.makeText(this, "Enter positive values.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (monthsPaid > totalMonths) {
            Toast.makeText(this, "Months paid can't exceed total months!", Toast.LENGTH_SHORT).show();
            return;
        }

        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.getDefault());
        double totalPaid = emi * monthsPaid;
        double totalToPay = emi * totalMonths;
        double remaining = totalToPay - totalPaid;

        emiResult = "Total Paid: " + currency.format(totalPaid)
                + "\nRemaining: " + currency.format(remaining);

        textEMIResult.setText(emiResult);
        resultCardEMISplit.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (TextUtils.isEmpty(emiResult)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("EMISplit Result", emiResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (TextUtils.isEmpty(emiResult)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, emiResult + " (via EMISplit!)");
        startActivity(Intent.createChooser(shareIntent, "Share EMISplit Result"));
    }

    private void resetAll() {
        inputEMI.setText("");
        inputMonthsPaid.setText("");
        inputTotalMonths.setText("");
        emiResult = "";
        textEMIResult.setText("Result will appear here");
        resultCardEMISplit.setVisibility(View.GONE);
    }
}