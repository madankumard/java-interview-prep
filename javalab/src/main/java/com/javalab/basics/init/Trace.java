package com.javalab.basics.init;

final class Trace {

    private Trace() {
    }

    static <T> T value(String label, T value) {
        System.out.println(label + " = " + value);
        return value;
    }

    static void step(String message) {
        System.out.println(message);
    }
}
