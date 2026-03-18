package org.hertever.staticpolymorphism;

public class StaticPolymorph implements A {

    @Override
    public String add(int a, String b) {
        return Integer.toString(a + Integer.parseInt(b));
    }

    @Override
    public int add(int a, int b) {
        return a + b;
    }
}
