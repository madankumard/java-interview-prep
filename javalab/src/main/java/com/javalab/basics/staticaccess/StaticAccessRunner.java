package com.javalab.basics.staticaccess;

public class StaticAccessRunner {

    public static void main(String[] args) {
        System.out.println("Before any cart: " + ShoppingCart.taxInfo());

        var anna = new ShoppingCart("Anna");
        anna.add(1000);
        anna.add(500);

        var ben = new ShoppingCart("Ben");
        ben.add(3000);

        System.out.println("After two carts: " + ShoppingCart.taxInfo());
        System.out.println("Anna total: " + ShoppingCart.format(anna.totalInCents()));
        System.out.println("Ben total:  " + ShoppingCart.format(ben.totalInCents()));
        System.out.println("Larger cart: " + ShoppingCart.larger(anna, ben).customer());

        // main is static too, so calling an instance method of this class needs an object
        new StaticAccessRunner().printFooter();
    }

    private void printFooter() {
        System.out.println("printFooter() runs on a StaticAccessRunner object");
    }
}
