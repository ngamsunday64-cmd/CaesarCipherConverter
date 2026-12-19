package com.example.caesarcipher;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText editPlaintext;
    private EditText editCiphertext;
    private EditText editKey;
    private Button btnConvert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editPlaintext = findViewById(R.id.editPlaintext);
        editCiphertext = findViewById(R.id.editCiphertext);
        editKey = findViewById(R.id.editKey);
        btnConvert = findViewById(R.id.btnConvert);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                convertText();
            }
        });
    }

    private void convertText() {
        String plaintext = editPlaintext.getText().toString();
        String ciphertext = editCiphertext.getText().toString();
        String keyText = editKey.getText().toString().trim();

        if (keyText.isEmpty()) {
            Toast.makeText(this, "Enter an encryption key.", Toast.LENGTH_SHORT).show();
            return;
        }

        int key;
        try {
            key = Integer.parseInt(keyText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "The key must be a whole number.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean plainIsEmpty = plaintext.trim().isEmpty();
        boolean cipherIsEmpty = ciphertext.trim().isEmpty();

        if (plainIsEmpty && cipherIsEmpty) {
            Toast.makeText(this, "Enter plaintext or ciphertext.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!plainIsEmpty && !cipherIsEmpty) {
            Toast.makeText(this, "Leave one text field empty before converting.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (plainIsEmpty) {
            editPlaintext.setText(caesarCipher(ciphertext, -key));
        } else {
            editCiphertext.setText(caesarCipher(plaintext, key));
        }
    }

    private String caesarCipher(String text, int shift) {
        int normalizedShift = ((shift % 26) + 26) % 26;
        char[] characters = text.toCharArray();

        for (int i = 0; i < characters.length; i++) {
            char current = characters[i];

            if (current >= 'A' && current <= 'Z') {
                characters[i] = (char) ('A' + (current - 'A' + normalizedShift) % 26);
            } else if (current >= 'a' && current <= 'z') {
                characters[i] = (char) ('a' + (current - 'a' + normalizedShift) % 26);
            }
            // Spaces, numbers, punctuation and other characters remain unchanged.
        }

        return new String(characters);
    }
}
