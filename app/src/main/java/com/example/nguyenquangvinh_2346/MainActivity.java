package com.example.nguyenquangvinh_2346;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView txtUsername;
    private  Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtUsername = findViewById(R.id.txtUsername);
        String username = txtUsername.getText().toString();
        btnLogin = findViewById(R.id.btnLogin);

        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);

        

    }
}