package com.deleon.budgetbud;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.textview.MaterialTextView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends ArrayAdapter<Expense> {

    private final Context context;
    private final List<Expense> expenses;

    public ExpenseAdapter(Context context, List<Expense> expenses) {
        super(context, 0, expenses);
        this.context = context;
        this.expenses = expenses;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_expense, parent, false);
        }

        Expense expense = expenses.get(position);

        MaterialTextView tvCategory = convertView.findViewById(R.id.tvCategory);
        MaterialTextView tvAmount = convertView.findViewById(R.id.tvAmount);
        MaterialTextView tvDate = convertView.findViewById(R.id.tvDate);
        MaterialTextView tvNote = convertView.findViewById(R.id.tvNote);
        View categoryIndicator = convertView.findViewById(R.id.categoryIndicator);

        tvCategory.setText(expense.getCategory());
        tvAmount.setText(String.format("₱%.2f", expense.getAmount()));
        tvDate.setText(formatDate(expense.getDate()));

        if (expense.getNote() != null && !expense.getNote().isEmpty()) {
            tvNote.setVisibility(View.VISIBLE);
            tvNote.setText(expense.getNote());
        } else {
            tvNote.setVisibility(View.GONE);
        }

        int color;
        switch (expense.getCategory()) {
            case "Food":
                color = context.getResources().getColor(R.color.category_food, null);
                break;
            case "Transportation":
                color = context.getResources().getColor(R.color.category_transport, null);
                break;
            case "School":
                color = context.getResources().getColor(R.color.category_school, null);
                break;
            default:
                color = context.getResources().getColor(R.color.category_others, null);
                break;
        }
        categoryIndicator.setBackgroundColor(color);

        return convertView;
    }

    private String formatDate(String rawDate) {
        try {
            SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat output = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
            Date d = input.parse(rawDate);
            return d != null ? output.format(d) : rawDate;
        } catch (ParseException e) {
            return rawDate;
        }
    }
}
