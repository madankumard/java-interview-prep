package com.javalab.basics.oop;

public class Wallet extends PaymentMethod {

    // Encapsulation: balance is private, so it can only change through topUp() and pay(),
    // and both of them check the amount first
    private double balance;

    public Wallet(String owner) {
        super(owner);
    }

    public void topUp(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("top-up must be positive: " + amount);
        }
        balance += amount;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String status() {
        return "balance " + balance;
    }
}
