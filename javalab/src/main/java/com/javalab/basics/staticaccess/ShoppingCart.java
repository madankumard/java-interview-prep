package com.javalab.basics.staticaccess;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    // static: one value for the whole class, exists even with no carts
    private static final int TAX_PERCENT = 20;
    private static int cartsCreated = 0;

    // instance: every cart has its own customer and its own items
    private final String customer;
    private final List<Long> itemPricesInCents = new ArrayList<>();

    public ShoppingCart(String customer) {
        this.customer = customer;
        cartsCreated++;
    }

    public void add(long priceInCents) {
        itemPricesInCents.add(priceInCents);
    }

    // instance method: runs on one cart (this), so it can use instance AND static members
    public long totalInCents() {
        long subtotal = 0;
        for (long price : itemPricesInCents) {
            subtotal += price;
        }
        return subtotal * (100 + TAX_PERCENT) / 100;
    }

    // static method: runs on no cart (there is no this), so it can only use static members directly
    public static String taxInfo() {
        return "tax " + TAX_PERCENT + "%, carts created: " + cartsCreated;
    }

    // static method that still works with instance data, because the carts are passed in
    public static ShoppingCart larger(ShoppingCart first, ShoppingCart second) {
        return first.totalInCents() >= second.totalInCents() ? first : second;
    }

    public String customer() {
        return customer;
    }

    public static String format(long cents) {
        return String.format("%d.%02d", cents / 100, cents % 100);
    }
}
