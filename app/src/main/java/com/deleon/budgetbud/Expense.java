package com.deleon.budgetbud;

public class Expense {
    private String id;
    private double amount;
    private String category;
    private String date;
    private String note;

    public Expense(String id, double amount, String category, String date, String note) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.note = note;
    }

    public String getId() { return id; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getNote() { return note; }
}
