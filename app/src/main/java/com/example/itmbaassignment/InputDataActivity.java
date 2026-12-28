package com.example.itmbaassignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.itmbaassignment.data.MuliloDatabase;
import com.example.itmbaassignment.data.PowerRecord;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InputDataActivity extends AppCompatActivity {

    private EditText etName, etPower, etHours, etTariff;
    private Spinner spinnerCategory;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.calculation_activity);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.calculation_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etName = findViewById(R.id.etApplianceName);
        etPower = findViewById(R.id.etPowerRating);
        etHours = findViewById(R.id.etDailyHours);
        etTariff = findViewById(R.id.etTariff);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        
        setupSpinner();

        Button btnCalculate = findViewById(R.id.btnCalculateSave);
        btnCalculate.setOnClickListener(v -> calculateAndSave());

        Button btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(v -> clearFields());
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.appliance_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
    }

    private void clearFields() {
        etName.setText("");
        etPower.setText("");
        etHours.setText("");
        etTariff.setText("");
        spinnerCategory.setSelection(0);
    }

    private void calculateAndSave() {
        // Checking if inputs are empty here
        String name = etName.getText().toString().trim();
        String powerStr = etPower.getText().toString().trim();
        String hoursStr = etHours.getText().toString().trim();
        String tariffStr = etTariff.getText().toString().trim();

        if (name.isEmpty() || powerStr.isEmpty() || hoursStr.isEmpty() || tariffStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double input_power = Double.parseDouble(powerStr);
        double input_hours = Double.parseDouble(hoursStr);
        double input_tariff = Double.parseDouble(tariffStr);
        String selected_category = spinnerCategory.getSelectedItem().toString();

        PowerRecord record = new PowerRecord();
        record.appliance_name = name;
        record.power_rating = input_power;
        record.daily_hours = input_hours;
        record.tariff_rate = input_tariff;
        record.category = selected_category;

        // Math part - adding 5% standby overhead
        record.daily_kwh = (input_power * input_hours) / 1000.0;
        // Mulilo specific standby factor
        record.monthly_kwh = (record.daily_kwh * 30.0) * 1.05;
        record.monthly_cost = record.monthly_kwh * input_tariff;

        // Rating logic - standard thresholds
        if (record.daily_kwh < 1.0) {
            record.energy_rating = "A";
            record.recommendation_text = "Excellent efficiency! Keep using this appliance wisely.";
        } else if (record.daily_kwh < 3.0) {
            record.energy_rating = "B";
            record.recommendation_text = "Good efficiency. Consider using during off-peak hours.";
        } else if (record.daily_kwh < 5.0) {
            record.energy_rating = "C";
            record.recommendation_text = "Average consumption. Try reducing usage hours if possible.";
        } else {
            record.energy_rating = "D";
            record.recommendation_text = "High consumption! Recommend replacing with an energy-efficient model.";
        }

        // Save to database now
        executor.execute(() -> {
            MuliloDatabase.getDb(getApplicationContext()).recordDao().insert(record);
            runOnUiThread(() -> {
                Intent intent = new Intent(InputDataActivity.this, ResultsActivity.class);
                intent.putExtra("appliance_name", record.appliance_name);
                intent.putExtra("daily_kwh", record.daily_kwh);
                intent.putExtra("monthly_kwh", record.monthly_kwh);
                intent.putExtra("monthly_cost", record.monthly_cost);
                intent.putExtra("energy_rating", record.energy_rating);
                intent.putExtra("recommendation", record.recommendation_text);
                startActivity(intent);
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}