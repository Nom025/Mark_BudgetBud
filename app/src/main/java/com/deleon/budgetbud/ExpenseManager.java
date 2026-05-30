package com.deleon.budgetbud;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ExpenseManager {
    private static final String PREFS_NAME = "BudgetBudPrefs";
    private static final String KEY_EXPENSES = "expenses";

    private final SharedPreferences prefs;

    public ExpenseManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void addExpense(double amount, String category, String date, String note) {
        List<Expense> expenses = getAllExpenses();
        String id = UUID.randomUUID().toString();
        expenses.add(new Expense(id, amount, category, date, note));
        saveAll(expenses);
    }

    public void deleteExpense(String id) {
        List<Expense> expenses = getAllExpenses();
        expenses.removeIf(e -> e.getId().equals(id));
        saveAll(expenses);
    }

    public List<Expense> getAllExpenses() {
        List<Expense> list = new ArrayList<>();
        String json = prefs.getString(KEY_EXPENSES, "[]");
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                list.add(new Expense(
                        obj.getString("id"),
                        obj.getDouble("amount"),
                        obj.getString("category"),
                        obj.getString("date"),
                        obj.optString("note", "")
                ));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Expense e : getAllExpenses()) {
            total += e.getAmount();
        }
        return total;
    }

    private void saveAll(List<Expense> expenses) {
        JSONArray arr = new JSONArray();
        for (Expense e : expenses) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", e.getId());
                obj.put("amount", e.getAmount());
                obj.put("category", e.getCategory());
                obj.put("date", e.getDate());
                obj.put("note", e.getNote());
                arr.put(obj);
            } catch (JSONException ex) {
                ex.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_EXPENSES, arr.toString()).apply();
    }
}
