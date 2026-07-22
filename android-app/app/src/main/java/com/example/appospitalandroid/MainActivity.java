package com.example.appospitalandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.appospitalandroid.data.DatabaseHelper;
import com.example.appospitalandroid.data.UserRepository;
import com.example.appospitalandroid.model.User;

public class MainActivity extends AppCompatActivity {
    private static final int USER_TYPE_PATIENT = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText emailField = findViewById(R.id.emailField);
        EditText passwordField = findViewById(R.id.passwordField);
        Button loginButton = findViewById(R.id.loginButton);
        TextView resultLabel = findViewById(R.id.resultLabel);

        UserRepository userRepository = new UserRepository(new DatabaseHelper(this));

        loginButton.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                resultLabel.setText("Inserisci email e password");
                return;
            }

            User user = userRepository.authenticate(email, password);
            if (user == null) {
                resultLabel.setText("Login fallito");
                return;
            }

            String role = (user.getType() == USER_TYPE_PATIENT) ? "Paziente" : "Medico";
            resultLabel.setText("Login OK - ruolo: " + role);
            Toast.makeText(this, "Accesso effettuato", Toast.LENGTH_SHORT).show();
        });
    }
}
