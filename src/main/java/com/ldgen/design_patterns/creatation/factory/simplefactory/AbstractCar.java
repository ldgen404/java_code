package com.ldgen.design_patterns.creatation.factory.simplefactory;

/**
 * 工厂的产品  抽象产品
 * 定义了所有汽车的共同特性 是vancar 和 minicar的父类
 */
public abstract class AbstractCar {

    String engine;

    public abstract void run(); // 所有的车都必须实现怎么 "跑"
}
