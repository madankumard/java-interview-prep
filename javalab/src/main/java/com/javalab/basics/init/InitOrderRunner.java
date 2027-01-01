package com.javalab.basics.init;

public class InitOrderRunner {

    public static void main(String[] args) {
        Trace.step("main starts: Vehicle and ElectricCar are not initialized yet");

        Trace.step("--- first new ElectricCar(\"Model A\") ---");
        new ElectricCar("Model A");

        Trace.step("--- second new ElectricCar(\"Model B\") ---");
        new ElectricCar("Model B");

        Trace.step("vehicleCount = " + Vehicle.vehicleCount);
    }
}
