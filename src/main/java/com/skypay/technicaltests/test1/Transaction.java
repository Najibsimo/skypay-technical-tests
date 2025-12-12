package com.skypay.technicaltests.test1;

import java.time.LocalDate;

public class Transaction {
    public enum Type { DEPOSIT, WITHDRAW }
    private final LocalDate date;
    private final int amount;
    private final Type type;

    public Transaction(LocalDate date, int amount, Type type) {
        if (date == null) throw new IllegalArgumentException("date null");
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        this.date = date;
        this.amount = amount;
        this.type = type;
    }

    public LocalDate getDate() { return date; }
    public int getSignedAmount() { return type == Type.DEPOSIT ? amount : -amount; }
    public int getAmount() { return amount; }
    public Type getType() { return type; }
}