package com.example.itmbaassignment.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface RecordDao {
    @Insert
    void insert(PowerRecord record);

    @Delete
    void delete(PowerRecord record);

    @Query("SELECT * FROM calculations ORDER BY timestamp DESC")
    List<PowerRecord> getAllCalculations();

    @Query("DELETE FROM calculations")
    void deleteAll();
}