package com.javalab.basics.staticvars;

public class StaticVsInstanceRunner {

    public static void main(String[] args) {
        System.out.println("main starts");
        System.out.println("sensors created before any object: " + TemperatureSensor.sensorsCreated());

        var kitchen = new TemperatureSensor("KITCHEN");
        var garage = new TemperatureSensor("GARAGE");

        kitchen.record(21.5);
        garage.record(9.0);

        System.out.println(kitchen);
        System.out.println(garage);
        System.out.println("sensors created: " + TemperatureSensor.sensorsCreated());
    }
}
