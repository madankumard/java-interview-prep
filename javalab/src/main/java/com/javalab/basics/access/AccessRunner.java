package com.javalab.basics.access;

import com.javalab.basics.access.bank.Auditor;
import com.javalab.basics.access.branch.Customer;
import com.javalab.basics.access.branch.SavingsAccount;

public class AccessRunner {

    public static void main(String[] args) {
        var account = new SavingsAccount();

        System.out.println(new Auditor().inspect(account));
        System.out.println(account.describe());
        System.out.println(new Customer().view(account));
    }
}
