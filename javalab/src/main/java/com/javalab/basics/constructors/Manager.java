package com.javalab.basics.constructors;

public class Manager extends Employee {

    private final int teamSize;

    public Manager(String name, int teamSize) {
        super(name, "Management", 90_000); // Employee has no no-arg constructor, so this call is required
        this.teamSize = teamSize;
        System.out.println("  Manager(name, teamSize) done");
    }

    @Override
    public String toString() {
        return super.toString() + ", team of " + teamSize;
    }
}
