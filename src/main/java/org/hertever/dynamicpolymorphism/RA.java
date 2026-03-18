package org.hertever.dynamicpolymorphism;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RA extends DynamicPolymorph {
    private int var;

    @Override
    public void run() {
        System.out.println("Run in RA" + var);
    }
}
