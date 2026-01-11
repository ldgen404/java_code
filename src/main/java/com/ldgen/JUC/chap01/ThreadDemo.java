package com.ldgen.JUC.chap01;

/**
 * 线程创建几种方式：
 * 1.继承Thread
 * 2.实现Runnable
 * 3.实现Callable
 * 4.线程池
 */
public class ThreadDemo {
    public static void main(String[] args) {
        new Thread(() -> System.out.println(Thread.currentThread().getName() + "lambada class runnable - run ..."), "t4").start();
    }
}
