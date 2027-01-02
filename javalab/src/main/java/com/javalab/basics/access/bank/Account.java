package com.javalab.basics.access.bank;

public class Account {

    public String bankName = "JavaBank";  // public: visible everywhere
    protected double balance = 100;       // protected: same package + subclasses in other packages
    String branchCode = "BLR-01";         // default (no modifier): same package only
    private String pin = "1234";          // private: this class only

    public boolean checkPin(String attempt) {
        return pin.equals(attempt);       // fine: private is visible inside its own class
    }
}
