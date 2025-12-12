package com.skypay.technicaltests.test1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Account {
    private final List<Transaction> transactions = new ArrayList<>();

    public void deposit(int amount, LocalDate date) {
        validateAmount(amount);
        transactions.add(new Transaction(date, amount, Transaction.Type.DEPOSIT));
    }

    public void withdraw(int amount, LocalDate date) {
        validateAmount(amount);
        int balance = computeBalanceAt(date,true);
        if (balance < amount) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal");
        }
        transactions.add(new Transaction(date, amount, Transaction.Type.WITHDRAW));
    }

    private void validateAmount(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
    }

    public void printStatement() {
        System.out.println("DATE | AMOUNT | BALANCE");

        List<Transaction> sorted = new ArrayList<>(transactions);
        Collections.sort(sorted, (a,b) -> a.getDate().compareTo(b.getDate()));
        List<String> lines = new ArrayList<>();
        int running = 0;
        for (Transaction t : sorted) {
            running += t.getSignedAmount();
            String line = String.format("%s | %d | %d", t.getDate(), t.getSignedAmount(), running);
            lines.add(line);
        }
        for (int i = lines.size()-1; i >= 0; i--) {
            System.out.println(lines.get(i));
        }
    }

    private int computeBalanceAt(LocalDate date, boolean includeSameDay) {
        int b = 0;
        for (Transaction t : transactions) {
            int cmp = t.getDate().compareTo(date);
            if (cmp < 0 || (includeSameDay && cmp == 0)) {
                b += t.getSignedAmount();
            }
        }
        return b;
    }
}