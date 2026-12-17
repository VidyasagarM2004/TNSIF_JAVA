package org.tnsif.cg.c2tc.finalkeyworddemonstration;

public class FinalOnVariable {

    // final instance variable, assigned at declaration
    final int maxUsers = 100;

    // static final = a true constant (naming convention: UPPER_CASE)
    static final double PI = 3.14159;

    // blank final variable, must be assigned once in the constructor
    final String name;

    FinalOnVariable(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        FinalOnVariable obj = new FinalOnVariable("Java");

        System.out.println("Max users : " + obj.maxUsers);
        System.out.println("PI        : " + PI);
        System.out.println("Name      : " + obj.name);

        // final local variable
        final int days = 7;
        System.out.println("Days      : " + days);

        // All of these cause compile errors if uncommented:
        // obj.maxUsers = 200;   // cannot assign a value to final variable
        // PI = 3.14;            // cannot assign a value to final variable
        // obj.name = "C++";     // cannot assign a value to final variable
        // days = 8;             // cannot assign a value to final variable
    }
}

