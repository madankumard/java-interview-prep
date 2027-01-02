package com.javalab.basics.constructors;

public class ConstructorChainRunner {

    // no constructor written, so the compiler adds a default one: VisitorBadge() { super(); }
    static class VisitorBadge {
        String label = "VISITOR";
    }

    public static void main(String[] args) {
        System.out.println("new Employee(\"Asha\"):");
        var asha = new Employee("Asha");
        System.out.println("  -> " + asha);

        System.out.println("new Manager(\"Ravi\", 5):");
        var ravi = new Manager("Ravi", 5);
        System.out.println("  -> " + ravi);

        System.out.println("new VisitorBadge() with no constructor written:");
        var badge = new VisitorBadge();
        System.out.println("  -> " + badge.label);
    }
}
