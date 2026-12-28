package com.example.itmbaassignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.results_activity);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.results_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvName = findViewById(R.id.tvApplianceName);
        TextView tvDaily = findViewById(R.id.tvDailyConsumption);
        TextView tvMonthly = findViewById(R.id.tvMonthlyConsumption);
        TextView tvCost = findViewById(R.id.tvMonthlyCost);
        TextView tvRating = findViewById(R.id.tvEnergyRating);
        TextView tvRec = findViewById(R.id.tvRecommendation);

        Intent intent = getIntent();
        String name = intent.getStringExtra("appliance_name");
        double dailyKWh = intent.getDoubleExtra("daily_kwh", 0);
        double monthlyKWh = intent.getDoubleExtra("monthly_kwh", 0);
        double monthlyCost = intent.getDoubleExtra("monthly_cost", 0);
        String rating = intent.getStringExtra("energy_rating");
        String recommendation = intent.getStringExtra("recommendation");

        tvName.setText(getString(R.string.label_appliance_name, name));
        tvDaily.setText(getString(R.string.label_daily_consumption, dailyKWh));
        tvMonthly.setText(getString(R.string.label_monthly_consumption, monthlyKWh));
        tvCost.setText(getString(R.string.label_monthly_cost, monthlyCost));
        tvRating.setText(getString(R.string.label_energy_rating, rating));
        tvRec.setText(getString(R.string.label_recommendation, recommendation));

        Button btnAgain = findViewById(R.id.btnCalculateAgain);
        btnAgain.setOnClickListener(v -> finish());

        Button btnExit = findViewById(R.id.btnExitResults);
        btnExit.setOnClickListener(v -> {
            Intent exitIntent = new Intent(Intent.ACTION_MAIN);
            exitIntent.addCategory(Intent.CATEGORY_HOME);
            exitIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(exitIntent);
            finishAffinity();
        });
    }
}