package com.ldgen.design_patterns.creatation.singleton;

/**
 * 饿汉式 - 双重检查锁
 */
public class Singleton {
    //私有构造方法
    private Singleton() {
    }

    //在成员位置创建该类的对象
    private static volatile Singleton instance = new Singleton();

    //对外提供静态方法
    public static Singleton getInstance() {
        //第一次判断，如果instance不为null，不进入抢锁阶段，直接返回实际
        if (instance == null) {
            synchronized (Singleton.class) {
                //抢到锁之后再次判断是否为空
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
