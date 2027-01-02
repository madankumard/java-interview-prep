package com.javalab.basics.constructors;

public class Employee {

    private final String name;
    private final String department;
    private final long salary;

    // overloaded constructors: each shorter one fills in a default and hands over with this(...)
    public Employee(String name) {
        this(name, "General");
        System.out.println("  Employee(name) done");
    }

    public Employee(String name, String department) {
        this(name, department, 50_000);
        System.out.println("  Employee(name, department) done");
    }

    // the one constructor that really sets the fields; super() to Object is added by the compiler
    public Employee(String name, String department, long salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        System.out.println("  Employee(name, department, salary) sets the fields");
    }

    @Override
    public String toString() {
        return name + " in " + department + ", salary " + salary;
    }
}
