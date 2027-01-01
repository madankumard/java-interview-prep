package com.javalab.basics.classobject;

public class ClassVsObjectRunner {

    public static void main(String[] args) {
        var alice = new BankAccount("Alice", 100);
        var bob = new BankAccount("Bob", 50);

        alice.deposit(50);
        System.out.println("After alice.deposit(50):");
        System.out.println("  " + alice);
        System.out.println("  " + bob);

        BankAccount alias = alice;
        alias.deposit(25);
        System.out.println("After alias.deposit(25):");
        System.out.println("  " + alice);

        System.out.println("alias == alice : " + (alias == alice));
        System.out.println("alice == bob   : " + (alice == bob));

        System.out.println("identity alice : " + System.identityHashCode(alice));
        System.out.println("identity alias : " + System.identityHashCode(alias));
        System.out.println("identity bob   : " + System.identityHashCode(bob));

        System.out.println("same class?    : " + (alice.getClass() == bob.getClass()));
        System.out.println("class name     : " + alice.getClass().getName());
    }
}
