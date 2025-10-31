package com.RelawanBaco;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import java.security.SecureRandom;

public class MainActivity extends AppCompatActivity {

    private EditText inputLength;
    private CheckBox checkNumbers, checkSymbols;
    private AppCompatButton btnGeneratePassword, btnCopyPassword, btnSharePassword, btnResetKeyForge;
    private CardView resultCardKeyForge;
    private TextView textPasswordResult;
    private String passwordResultText = "";

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?/|";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputLength = findViewById(R.id.inputLength);
        checkNumbers = findViewById(R.id.checkNumbers);
        checkSymbols = findViewById(R.id.checkSymbols);
        btnGeneratePassword = findViewById(R.id.btnGeneratePassword);
        btnCopyPassword = findViewById(R.id.btnCopyPassword);
        btnSharePassword = findViewById(R.id.btnSharePassword);
        btnResetKeyForge = findViewById(R.id.btnResetKeyForge);
        resultCardKeyForge = findViewById(R.id.resultCardKeyForge);
        textPasswordResult = findViewById(R.id.textPasswordResult);

        btnGeneratePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generatePassword();
            }
        });

        btnCopyPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyPasswordResult();
            }
        });

        btnSharePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sharePasswordResult();
            }
        });

        btnResetKeyForge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyPassword.setVisibility(View.GONE);
        btnSharePassword.setVisibility(View.GONE);
        resultCardKeyForge.setVisibility(View.GONE);
    }

    private void generatePassword() {
        String lengthStr = inputLength.getText().toString().trim();

        if (TextUtils.isEmpty(lengthStr)) {
            passwordResultText = "Please enter password length.";
            textPasswordResult.setText(passwordResultText);
            resultCardKeyForge.setVisibility(View.VISIBLE);
            btnCopyPassword.setVisibility(View.GONE);
            btnSharePassword.setVisibility(View.GONE);
            return;
        }

        int length = Integer.parseInt(lengthStr);
        if (length < 4 || length > 128) {
            passwordResultText = "Length must be between 4 and 128.";
            textPasswordResult.setText(passwordResultText);
            resultCardKeyForge.setVisibility(View.VISIBLE);
            btnCopyPassword.setVisibility(View.GONE);
            btnSharePassword.setVisibility(View.GONE);
            return;
        }

        boolean includeNumbers = checkNumbers.isChecked();
        boolean includeSymbols = checkSymbols.isChecked();

        String charSet = LOWER + UPPER;
        if (includeNumbers) charSet += NUMBERS;
        if (includeSymbols) charSet += SYMBOLS;

        if (charSet.length() < 4) {
            passwordResultText = "Select at least one character type.";
            textPasswordResult.setText(passwordResultText);
            resultCardKeyForge.setVisibility(View.VISIBLE);
            btnCopyPassword.setVisibility(View.GONE);
            btnSharePassword.setVisibility(View.GONE);
            return;
        }

        passwordResultText = generateRandomPassword(length, charSet);

        textPasswordResult.setText(passwordResultText);
        resultCardKeyForge.setVisibility(View.VISIBLE);
        btnCopyPassword.setVisibility(View.VISIBLE);
        btnSharePassword.setVisibility(View.VISIBLE);
    }

    private String generateRandomPassword(int length, String charSet) {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(charSet.length());
            sb.append(charSet.charAt(idx));
        }
        return sb.toString();
    }

    private void copyPasswordResult() {
        if (!TextUtils.isEmpty(passwordResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("KeyForge Password", passwordResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Password copied to clipboard");
        }
    }

    private void sharePasswordResult() {
        if (!TextUtils.isEmpty(passwordResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, passwordResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Password"));
        }
    }

    private void resetAll() {
        inputLength.setText("");
        checkNumbers.setChecked(false);
        checkSymbols.setChecked(false);
        resultCardKeyForge.setVisibility(View.GONE);
        btnCopyPassword.setVisibility(View.GONE);
        btnSharePassword.setVisibility(View.GONE);
        passwordResultText = "";
    }

    private void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}