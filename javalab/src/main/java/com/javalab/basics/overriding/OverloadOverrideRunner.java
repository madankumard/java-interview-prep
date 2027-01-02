package com.javalab.basics.overriding;

import java.io.IOException;

public class OverloadOverrideRunner {

    public static void main(String[] args) throws IOException {
        ReportExporter exporter = new PdfExporter(); // declared type ReportExporter, actual object PdfExporter

        System.out.println("-- overloading: picked at compile time from the argument types --");
        System.out.println(exporter.export("Sales"));
        System.out.println(exporter.export("Sales", 3));
        Object title = "Sales";
        System.out.println(exporter.export(title)); // a String object, but the declared type is Object

        System.out.println("-- overriding: picked at runtime from the actual object --");
        System.out.println(exporter.format());

        System.out.println("-- static method: hidden, picked from the declared type --");
        System.out.println(exporter.kind());    // the object is a PdfExporter, but ReportExporter.kind() runs
        System.out.println(PdfExporter.kind());

        System.out.println("-- private method: not overridden --");
        System.out.println(exporter.printFooter());
    }
}
