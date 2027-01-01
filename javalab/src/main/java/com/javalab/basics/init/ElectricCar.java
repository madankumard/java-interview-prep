package com.javalab.basics.init;

public class ElectricCar extends Vehicle {

    private static int batteryModels = Trace.value("ElectricCar static field batteryModels", 3);

    static {
        Trace.step("ElectricCar static block");
    }

    private int batteryKwh = Trace.value("ElectricCar instance field batteryKwh", 75);

    private String model;

    {
        Trace.step("ElectricCar instance block");
    }

    public ElectricCar(String model) {
        super();
        this.model = model;
        Trace.step("ElectricCar constructor, model = " + model);
    }

    @Override
    protected void describe() {
        Trace.step("ElectricCar.describe() sees brand = " + brand
                + ", batteryKwh = " + batteryKwh + ", model = " + model);
    }
}
