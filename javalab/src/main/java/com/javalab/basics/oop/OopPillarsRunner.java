package com.javalab.basics.oop;

import java.util.List;

public class OopPillarsRunner {

    public static void main(String[] args) {
        var card = new CreditCard("Asha", 50);
        var wallet = new Wallet("Ravi");
        wallet.topUp(30);

        // Polymorphism: the same call, pay(40), runs CreditCard's or Wallet's version at runtime
        List<PaymentMethod> methods = List.of(card, wallet);
        for (PaymentMethod method : methods) {
            boolean paid = method.pay(40);
            System.out.println(method.label() + " pays 40 -> "
                    + (paid ? "OK" : "DECLINED") + ", " + method.status());
        }
    }
}
