package com.javalab.basics.init;

public class Vehicle {

    static int vehicleCount = Trace.value("Vehicle static field vehicleCount", 0);

    static {
        Trace.step("Vehicle static block");
    }

    protected String brand = Trace.value("Vehicle instance field brand", "Generic");

    {
        Trace.step("Vehicle instance block");
    }

    public Vehicle() {
        Trace.step("Vehicle constructor");
        vehicleCount++;
        describe();
    }

    protected void describe() {
        Trace.step("Vehicle.describe()");
    }
}
