package com.javalab.basics.access.bank;

// Same package as Account, not a subclass: sees public, protected and default, but not private
public class Auditor {

    public String inspect(Account account) {
        return "Auditor (same package):           bankName=" + account.bankName
                + ", balance=" + account.balance
                + ", branchCode=" + account.branchCode;
    }
}
