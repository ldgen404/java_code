package com.ldgen.java_code.java9.java8test;

public class main {
    public static void main(String[] args) {
        // 调用 a() 方法
        new OldImpl().a();
        // 调用 b() 方法
        Old.b();

        // 调用 d1() 方法
        new OldImpl().d1();
        // 调用 d2() 方法
        Old.d2();
    }
}
