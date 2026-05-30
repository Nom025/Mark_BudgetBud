package com.deleon.budgetbud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewExpenses;
    private TextView tvTotal;
    private TextView tvEmptyState;
    private ExpenseAdapter adapter;
    private ExpenseManager expenseManager;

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

        expenseManager = new ExpenseManager(this);

        listViewExpenses = findViewById(R.id.listViewExpenses);
        tvTotal = findViewById(R.id.tvTotal);
        tvEmptyState = findViewById(R.id.tvEmptyState);

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddExpenseActivity.class);
            startActivity(intent);
        });

        listViewExpenses.setOnItemLongClickListener((parent, view, position, id) -> {
            Expense expense = (Expense) adapter.getItem(position);
            showDeleteDialog(expense);
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        List<Expense> expenses = expenseManager.getAllExpenses();
        adapter = new ExpenseAdapter(this, expenses);
        listViewExpenses.setAdapter(adapter);

        double total = expenseManager.getTotalExpenses();
        tvTotal.setText(String.format("₱%.2f", total));

        if (expenses.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            listViewExpenses.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            listViewExpenses.setVisibility(View.VISIBLE);
        }
    }

    private void showDeleteDialog(Expense expense) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Delete Expense")
                .setMessage("Are you sure you want to delete this entry?\n\n"
                        + expense.getCategory() + " — ₱" + String.format("%.2f", expense.getAmount()))
                .setPositiveButton("Delete", (dialog, which) -> {
                    expenseManager.deleteExpense(expense.getId());
                    refreshList();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}