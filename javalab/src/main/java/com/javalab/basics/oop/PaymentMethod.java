package com.javalab.basics.oop;

// Abstraction: callers only see "something that can pay", not how each kind pays.
// Inheritance: subclasses inherit label() from here; owner stays private and is only set via super(owner).
public abstract class PaymentMethod {

    private final String owner;

    protected PaymentMethod(String owner) {
        this.owner = owner;
    }

    public abstract boolean pay(double amount);

    public abstract String status();

    public String label() {
        return getClass().getSimpleName() + " (" + owner + ")";
    }
}
