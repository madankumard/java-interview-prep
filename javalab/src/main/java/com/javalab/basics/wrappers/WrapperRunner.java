package com.javalab.basics.wrappers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WrapperRunner {

    public static void main(String[] args) {
        System.out.println("-- autoboxing and unboxing --");
        Integer boxed = 42;             // autoboxing: the compiler writes Integer.valueOf(42)
        int unboxed = boxed;            // unboxing: the compiler writes boxed.intValue()
        List<Integer> scores = new ArrayList<>();
        scores.add(7);                  // a List can only hold objects, so 7 is boxed
        System.out.println("boxed = " + boxed + ", unboxed = " + unboxed + ", scores = " + scores);

        System.out.println("-- Integer cache: valueOf() reuses objects from -128 to 127 --");
        Integer small1 = 127;
        Integer small2 = 127;
        Integer big1 = 128;
        Integer big2 = 128;
        System.out.println("127 == 127      : " + (small1 == small2));
        System.out.println("128 == 128      : " + (big1 == big2));
        System.out.println("128 equals 128  : " + big1.equals(big2));

        System.out.println("-- unboxing null --");
        Map<String, Integer> stock = new HashMap<>();
        stock.put("apples", 10);
        Integer pears = stock.get("pears");
        System.out.println("stock.get(\"pears\") = " + pears);
        try {
            int pearCount = stock.get("pears"); // unboxing null
            System.out.println("pearCount = " + pearCount);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
        int safeCount = stock.getOrDefault("pears", 0);
        System.out.println("getOrDefault      = " + safeCount);
    }
}
