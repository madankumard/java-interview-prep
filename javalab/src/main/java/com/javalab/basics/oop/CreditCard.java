package com.javalab.basics.oop;

public class CreditCard extends PaymentMethod {

    private final double creditLimit;
    private double used;

    public CreditCard(String owner, double creditLimit) {
        super(owner);
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean pay(double amount) {
        if (used + amount > creditLimit) {
            return false;
        }
        used += amount;
        return true;
    }

    @Override
    public String status() {
        return "used " + used + " of " + creditLimit;
    }
}
