package com.ldgen.java_code.java9.java8test;

public interface Old {
    default void d1() {
        System.out.println("Old::d1");
    }

    static void d2() {
        System.out.println("Old::d2");
    }

    default void a() {
        d1();
    }

    static void b() {
        d2();
    }
}
