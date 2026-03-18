package org.hertever.dynamicpolymorphism;

public class Main {
    public static void fn(DynamicPolymorph a) {
        // Pattern matching with instanceof for type-specific handling
        if (a instanceof RA t) {
            t.setVar(5);
            t.run();
        } else if (a instanceof RB t) {
            t.setVar(5.0);
            t.run();
        } else {
            a.run();
        }
    }

    public static void main(String[] args) {
        // Demonstrating Dynamic Polymorphism (Method Overriding)

        // Reference type is DynamicPolymorph, but actual objects are of subclass types
        DynamicPolymorph a1 = new RA();
        DynamicPolymorph a2 = new RB();
        DynamicPolymorph a3 = new DynamicPolymorph();

        // Method resolution happens at runtime based on actual object type
        fn(a1);  // Calls RA's run() method
        fn(a2);  // Calls RB's run() method
        fn(a3);  // Calls DynamicPolymorph's run() method
    }
}
