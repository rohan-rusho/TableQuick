package com.picklesfox.neonlogomaker;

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
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private EditText inputNumber;
    private AppCompatButton btnGenerateTable, btnCopyTable, btnShareTable, btnResetTable;
    private CardView resultCardTableQuick;
    private TextView textTableResult;
    private String generatedTable = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber = findViewById(R.id.inputNumber);
        btnGenerateTable = findViewById(R.id.btnGenerateTable);
        btnCopyTable = findViewById(R.id.btnCopyTable);
        btnShareTable = findViewById(R.id.btnShareTable);
        btnResetTable = findViewById(R.id.btnResetTable);
        resultCardTableQuick = findViewById(R.id.resultCardTableQuick);
        textTableResult = findViewById(R.id.textTableResult);

        btnGenerateTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateTable();
            }
        });

        btnCopyTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyTableResult();
            }
        });

        btnShareTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareTableResult();
            }
        });

        btnResetTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetTable();
            }
        });
    }

    private void generateTable() {
        String numStr = inputNumber.getText().toString().trim();
        if (TextUtils.isEmpty(numStr)) {
            Toast.makeText(this, "Please enter a number!", Toast.LENGTH_SHORT).show();
            return;
        }
        int num;
        try {
            num = Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (num < 0 || num > 999) {
            Toast.makeText(this, "Enter a number between 0 and 999.", Toast.LENGTH_SHORT).show();
            return;
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            builder.append(num).append(" × ").append(i).append(" = ").append(num * i).append("\n");
        }
        generatedTable = builder.toString().trim();
        textTableResult.setText(generatedTable);
        resultCardTableQuick.setVisibility(View.VISIBLE);
    }

    private void copyTableResult() {
        if (TextUtils.isEmpty(generatedTable)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TableQuick Result", generatedTable);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareTableResult() {
        if (TextUtils.isEmpty(generatedTable)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, generatedTable + " (via TableQuick!)");
        startActivity(Intent.createChooser(shareIntent, "Share TableQuick Result"));
    }

    private void resetTable() {
        inputNumber.setText("");
        generatedTable = "";
        textTableResult.setText("Table will appear here");
        resultCardTableQuick.setVisibility(View.GONE);
    }
}