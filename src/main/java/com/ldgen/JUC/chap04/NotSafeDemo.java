package com.ldgen.JUC.chap04;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 创建多个线程，对List接口的常用实现类ArrayList进行add操作
 */
public class NotSafeDemo {
    public static void main(String[] args) {
        // 创建一个ArrayList
//        List<String> list = new ArrayList<>();
//        List<String> list = Collections.synchronizedList(new ArrayList<>());
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();


        //开启多个线程对list进行操作
        for (int i = 0; i < 100; i++) {
            new Thread(()->{
                list.add(UUID.randomUUID().toString());
                //打印然后
                System.out.println("AAA"+list);
            },"AAA").start();

            new Thread(()->{
                list.add(UUID.randomUUID().toString());
                //打印然后
                System.out.println("BBB"+list);
            },"BBB").start();
        }
    }
}
