package com.javalab.basics.access.branch;

import com.javalab.basics.access.bank.Account;

// Other package, not a subclass: sees only public members
public class Customer {

    public String view(Account account) {
        return "Customer (other pkg, not child):  bankName=" + account.bankName
                + ", pin correct? " + account.checkPin("1234");
    }
}
