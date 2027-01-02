package com.javalab.basics.overriding;

import java.io.IOException;

public class ReportExporter {

    // Overloading: same name, different parameter lists; the compiler picks one from the argument types
    public String export(String title) {
        return "export(String): " + title;
    }

    public String export(String title, int copies) {
        return "export(String, int): " + title + " x" + copies;
    }

    public String export(Object content) {
        return "export(Object): " + content;
    }

    // Overriding target: PdfExporter replaces this method
    protected Object format() throws IOException {
        return "ReportExporter.format(): plain text";
    }

    // static: a subclass can only hide it, not override it
    public static String kind() {
        return "ReportExporter.kind()";
    }

    // private: not inherited, so a subclass cannot override it
    private String footer() {
        return "ReportExporter.footer()";
    }

    public String printFooter() {
        return footer();
    }
}
