package com.example.studentportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView backButton;
    private TextView studentName, studentId, studentEmail;
    private Button logoutButton;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sharedPreferences = getSharedPreferences("StudentPortalPrefs", MODE_PRIVATE);

        backButton = findViewById(R.id.backButton);
        studentName = findViewById(R.id.studentName);
        studentId = findViewById(R.id.studentId);
        studentEmail = findViewById(R.id.studentEmail);
        logoutButton = findViewById(R.id.logoutButton);

        // Set student data
        String username = sharedPreferences.getString("username", "Student");
        studentName.setText(username);
        studentId.setText("ID: STU2024001");
        studentEmail.setText("Email: " + username.toLowerCase() + "@student.edu.pk");

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clear login state
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                // Go back to login
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}