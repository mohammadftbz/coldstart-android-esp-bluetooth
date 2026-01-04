package com.example.coldstart;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etPassword;
    private TextView tvLog;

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

        // Initialize UI widgets
        etPassword = findViewById(R.id.etPassword);
        tvLog = findViewById(R.id.tvLog);

        Button btnStart = findViewById(R.id.btnStart);
        Button btnStatus = findViewById(R.id.btnStatus);

        btnStart.setOnClickListener(v -> {
            String pwd = etPassword.getText() != null ? etPassword.getText().toString() : "";
            if (TextUtils.isEmpty(pwd)) {
                appendLog("رمز را وارد کنید.");
            } else {
                appendLog("Start زده شد با رمز: " + pwd);
            }
        });

        btnStatus.setOnClickListener(v -> appendLog("درخواست وضعیت ارسال شد."));
    }

    // Appends a message as a new line to tvLog
    private void appendLog(String msg) {
        if (tvLog == null) return;
        String current = tvLog.getText() != null ? tvLog.getText().toString() : "";
        if (current.isEmpty()) {
            tvLog.setText(msg);
        } else {
            tvLog.setText(current + "\n" + msg);
        }
    }
}