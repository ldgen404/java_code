package com.ldgen.design_patterns.creatation.singleton;

/**
 * 饿汉式 - 静态成员变量
 */
public class Singleton_ehan {
    private Singleton_ehan() {
    }

    //在成员位置创建该类的对象
    private static Singleton_ehan instance = new Singleton_ehan();

    //对外提供静态方法获取该对象
    public  static  Singleton_ehan getInstance() {
        return instance;
    }
}
