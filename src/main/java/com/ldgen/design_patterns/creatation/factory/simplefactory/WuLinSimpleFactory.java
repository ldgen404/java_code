package com.ldgen.design_patterns.creatation.factory.simplefactory;

/**
 * 简单工厂
 * 根据 传入的参数决定创建那个具体的产品
 */
public class WuLinSimpleFactory {

    public AbstractCar newCar(String type) {
        if ("van".equals(type)) {
            return new VanCar();
        } else if ("mini".equals(type)) {
            return new MiniCar();
        }

        return null;// 不支持的类型
    }
}
