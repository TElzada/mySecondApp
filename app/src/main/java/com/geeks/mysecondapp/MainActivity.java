package com.geeks.mysecondapp;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    EditText emailEditText, passwordEditText;
    Button loginButton;
    TextView txtInstructions, txtHello, txtEnter;
    LinearLayout firstContainer;
    LinearLayout secondContainer;

    String correctEmail = "admin";
    String correctPassword = "admin";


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
        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.login_button);
        txtInstructions = findViewById(R.id.txt_instructions);
        txtHello = findViewById(R.id.txt_hello);
        txtEnter = findViewById(R.id.txt_enter);
        firstContainer = findViewById(R.id.first_container);
        secondContainer = findViewById(R.id.second_container);

        loginButton.setBackgroundColor(Color.GRAY);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!emailEditText.getText().toString().isEmpty() &&
                        !passwordEditText.getText().toString().isEmpty()) {
                    loginButton.setBackgroundColor(Color.parseColor("#FFA500"));
                } else {
                    loginButton.setBackgroundColor(Color.GRAY);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };
        emailEditText.addTextChangedListener(textWatcher);
        passwordEditText.addTextChangedListener(textWatcher);

        loginButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (email.equals(correctEmail) && password.equals(correctPassword)) {
                firstContainer.setVisibility(View.GONE);
                secondContainer.setVisibility(View.GONE);
                txtInstructions.setVisibility(View.GONE);
                txtEnter.setVisibility(View.GONE);
                txtHello.setVisibility(View.VISIBLE);
                Snackbar.make(v, "Вы успешно зарегистрировались!", Snackbar.LENGTH_SHORT).show();
            } else {
                Snackbar.make(v, "Неправильно введён пароль или почта", Snackbar.LENGTH_SHORT).show();
            }
        });
    }

}