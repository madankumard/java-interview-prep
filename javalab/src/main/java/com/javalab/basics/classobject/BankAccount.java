package com.javalab.basics.classobject;

public class BankAccount {

    private final String owner;
    private long balance;

    public BankAccount(String owner, long openingBalance) {
        this.owner = owner;
        this.balance = openingBalance;
    }

    public void deposit(long amount) {
        balance += amount;
    }

    public String owner() {
        return owner;
    }

    public long balance() {
        return balance;
    }

    @Override
    public String toString() {
        return owner + ": " + balance;
    }
}
