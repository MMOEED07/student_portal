package com.example.studentportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class DashboardActivity extends AppCompatActivity {

    private TextView welcomeText;
    private CardView attendanceCard, marksCard, timetableCard, noticesCard, profileCard;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sharedPreferences = getSharedPreferences("StudentPortalPrefs", MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "Student");

        // Initialize views
        welcomeText = findViewById(R.id.welcomeText);
        welcomeText.setText("Welcome, " + username + "!");

        attendanceCard = findViewById(R.id.attendanceCard);
        marksCard = findViewById(R.id.marksCard);
        timetableCard = findViewById(R.id.timetableCard);
        noticesCard = findViewById(R.id.noticesCard);
        profileCard = findViewById(R.id.profileCard);

        // Set click listeners
        attendanceCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, AttendanceActivity.class));
            }
        });

        marksCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, MarksActivity.class));
            }
        });

        timetableCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, TimetableActivity.class));
            }
        });

        noticesCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, NoticesActivity.class));
            }
        });

        profileCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
            }
        });
    }

    @Override
    public void onBackPressed() {
        // Do nothing or show exit dialog
        finishAffinity(); // Close app completely
    }
}
