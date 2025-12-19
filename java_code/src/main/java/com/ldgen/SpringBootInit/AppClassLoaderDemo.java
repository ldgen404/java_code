package com.ldgen.SpringBootInit;

import java.util.HashSet;

public class AppClassLoaderDemo {
    public static void main(String[] args) {
        ClassLoader classLoader = AppClassLoaderDemo.class.getClassLoader();
        System.out.println(classLoader);

    }
}
