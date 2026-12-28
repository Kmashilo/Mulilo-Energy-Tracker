package com.example.itmbaassignment.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "calculations")
public class PowerRecord {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String appliance_name;
    public double power_rating;
    public double daily_hours;
    public double tariff_rate;
    public String category;
    
    public double daily_kwh;
    public double monthly_kwh;
    public double monthly_cost;
    public String energy_rating;
    public String recommendation_text;
    public long timestamp;

    public PowerRecord() {
        this.timestamp = System.currentTimeMillis();
    }
}