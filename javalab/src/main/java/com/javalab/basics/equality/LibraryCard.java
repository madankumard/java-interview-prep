package com.javalab.basics.equality;

// Does NOT override equals(): it inherits Object.equals(), which is the same as ==
public class LibraryCard {

    private final String number;

    public LibraryCard(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "LibraryCard " + number;
    }
}
