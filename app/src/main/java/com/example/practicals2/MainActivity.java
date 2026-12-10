
package com.example.practicals2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    EditText password1, password2;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        password1 = findViewById(R.id.etPassword1);
        password2 = findViewById(R.id.etPassword2);

        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        btnSubmit.setOnClickListener(v -> {

            String pass1 = password1.getText().toString();
            String pass2 = password2.getText().toString();

            if (pass1.equals(pass2)) {

                tvResult.setText("Passwords are SAME");

            } else {

                tvResult.setText("Passwords are DIFFERENT");

            }

        });
    }
}
