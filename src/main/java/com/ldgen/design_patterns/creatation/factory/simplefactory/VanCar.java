package com.ldgen.design_patterns.creatation.factory.simplefactory;

public class VanCar extends AbstractCar{

    public VanCar() {
        this.engine = "单杠柴油机";
    }

    @Override
    public void run() {
        System.out.println(engine+"===>嗒嗒嗒......");
    }
}
