package com.ldgen.design_patterns.creatation.singleton;

public class Singleton_ehan {
    private Singleton_ehan() {
    }

    //在成员位置创建该类的对象
    private static Singleton_ehan instance;

    //对外提供静态方法获取该对象
    public static synchronized Singleton_ehan getInstance(){
        if(instance == null){
            instance  = new Singleton_ehan();
        }
        return  instance;
    }
}
