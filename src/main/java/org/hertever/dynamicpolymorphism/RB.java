package org.hertever.dynamicpolymorphism;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RB extends DynamicPolymorph {
    private double var;

    @Override
    public void run() {
        System.out.println("Run in RB" + var);
    }
}
