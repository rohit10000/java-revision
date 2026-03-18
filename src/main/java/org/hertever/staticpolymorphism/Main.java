package org.hertever.staticpolymorphism;

public class Main {
    public static void main(String[] args) {
        // Demonstrating Static Polymorphism (Method Overloading)
        A a = new StaticPolymorph();

        // Calling overloaded add method with two integers
        System.out.println("add(2, 3) = " + a.add(2, 3));

        // Calling overloaded add method with int and String
        System.out.println("add(4, \"5\") = " + a.add(4, "5"));
    }
}
