package com.skypay.technicaltests.test2;

public class User {
    private final int userId;
    private int balance;

    public User(int userId, int balance) {
        if (balance < 0) throw new IllegalArgumentException("balance negative");
        this.userId = userId;
        this.balance = balance;
    }

    public int getUserId() { return userId; }
    public int getBalance() { return balance; }

    public void debit(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount negative");
        if (balance < amount) throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", balance=" + balance +
                '}';
    }
}