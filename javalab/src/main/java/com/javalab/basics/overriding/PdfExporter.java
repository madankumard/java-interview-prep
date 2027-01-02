package com.javalab.basics.overriding;

public class PdfExporter extends ReportExporter {

    // Overriding: same name and parameters; access can be wider (protected -> public),
    // the return type can be a subtype (Object -> String), and checked exceptions can be dropped
    @Override
    public String format() {
        return "PdfExporter.format(): PDF bytes";
    }

    // Method hiding: a new static method with the same signature; @Override is not allowed here
    public static String kind() {
        return "PdfExporter.kind()";
    }

    // A new, unrelated method: the parent's private footer() is not visible here
    private String footer() {
        return "PdfExporter.footer()";
    }
}
