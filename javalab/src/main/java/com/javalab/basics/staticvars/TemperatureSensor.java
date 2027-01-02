package com.javalab.basics.staticvars;

import java.util.HashMap;
import java.util.Map;

public class TemperatureSensor {

    // static: one shared table for the whole class, filled once by the static block below
    private static final Map<String, Double> CALIBRATION_OFFSETS;

    // static: one shared counter, no matter how many sensors exist
    private static int sensorsCreated = 0;

    static {
        System.out.println("TemperatureSensor static block: loading calibration table");
        var offsets = new HashMap<String, Double>();
        for (String line : """
                KITCHEN=-0.5
                GARAGE=1.2
                OFFICE=0.0
                """.lines().toList()) {
            String[] parts = line.split("=");
            offsets.put(parts[0], Double.parseDouble(parts[1]));
        }
        CALIBRATION_OFFSETS = Map.copyOf(offsets);
    }

    // instance: every sensor object has its own copy of these
    private final int id;
    private final String room;
    private double lastReading;

    public TemperatureSensor(String room) {
        this.room = room;
        this.id = ++sensorsCreated;
    }

    public void record(double rawCelsius) {
        lastReading = rawCelsius + CALIBRATION_OFFSETS.getOrDefault(room, 0.0);
    }

    public static int sensorsCreated() {
        return sensorsCreated;
    }

    @Override
    public String toString() {
        return "Sensor #" + id + " (" + room + ") last reading = " + lastReading;
    }
}
