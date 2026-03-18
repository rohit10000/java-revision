package org.hertever;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

public class Main {
    public static void fn(DynamicPolymorph a) {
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
        A a = new StaticPolymorph();
        System.out.println(a.add(2, 3));
        System.out.println(a.add(4, "5"));


        DynamicPolymorph a1 = new RA();
        DynamicPolymorph a2 = new RB();
        DynamicPolymorph a3 = new DynamicPolymorph();
        fn(a1);
        fn(a2);
        fn(a3);


    }
}

class StaticPolymorph implements  A {

    @Override
    public String add(int a, String b) {
        return Integer.toString(a + Integer.parseInt(b));
    }

    @Override
    public int add(int a, int b) {
        return a + b;
    }
}

interface A {
    String add(int a, String b);
    int add(int a, int b);
}

class DynamicPolymorph {
    void run () {
        System.out.println("Run in Dynamic polymorph.");
    }
}

@Setter
@Getter
class RA extends DynamicPolymorph {
    private int var;
    @Override
    void run() {
        System.out.println("Run in RA" + var);
    }
}

@Setter
@Getter
class RB extends DynamicPolymorph {
    private double var;
    @Override
    void run() {
        System.out.println("Run in RB" + var);
    }
}