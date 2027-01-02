package com.javalab.basics.access.branch;

import com.javalab.basics.access.bank.Account;

// Other package, subclass of Account: sees public, and protected through inheritance, but not default or private
public class SavingsAccount extends Account {

    public String describe() {
        return "SavingsAccount (other pkg, child): bankName=" + bankName
                + ", balance=" + balance;
    }
}
