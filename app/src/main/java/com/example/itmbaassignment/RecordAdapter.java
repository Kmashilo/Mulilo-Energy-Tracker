package com.example.itmbaassignment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.itmbaassignment.data.PowerRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.ViewHolder> {

    private List<PowerRecord> records = new ArrayList<>();

    public void setRecords(List<PowerRecord> records) {
        this.records = records;
        notifyDataSetChanged();
    }

    public PowerRecord getRecordAt(int position) {
        return records.get(position);
    }

    public void removeItem(int position) {
        records.remove(position);
        notifyItemRemoved(position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_calculation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PowerRecord item = records.get(position);
        holder.tvName.setText(item.appliance_name);
        holder.tvCategory.setText(item.category);
        holder.tvCost.setText(String.format(Locale.getDefault(), "Cost: R %.2f", item.monthly_cost));
        holder.tvRating.setText("Rating: " + item.energy_rating);
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvCost, tvRating;

        ViewHolder(View view) {
            super(view);
            tvName = view.findViewById(R.id.itemApplianceName);
            tvCategory = view.findViewById(R.id.itemCategory);
            tvCost = view.findViewById(R.id.itemMonthlyCost);
            tvRating = view.findViewById(R.id.itemRating);
        }
    }
}