package com.ldgen.JUC.chap02;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 两个线程操作一个初始值为0的变量，实现一个线程对变量增加1，一个线程对变量减少1，交替10轮。
 */

class ShareDataOne {

    private Integer number = 0;

    private Lock lock = new ReentrantLock();
    final Condition condition = lock.newCondition(); // 初始化condition对象

    /**
     * +1
     */
    public void increment() throws InterruptedException {
        lock.lock();

        try {
            //判断
            while (number != 0) {
//                this.wait();
                condition.await();
            }

            //干活
            number++;
            System.out.println(Thread.currentThread().getName() + ":" + number);

            //通知
//            this.notifyAll();
            condition.signalAll();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }

    public void decrement() throws InterruptedException {
        lock.lock();
        try {
            while (number != 1) {
//                this.wait();
                condition.await();
            }
            number--;
            System.out.println(Thread.currentThread().getName() + ":" + number);

//            this.notifyAll();
            condition.signalAll();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

}


/**
 * 现在两个线程，
 * 可以操作初始值为零的一个变量，
 * 实现一个线程对该变量加1，一个线程对该变量减1，
 * 交替，10轮。
 * <p>
 * 笔记：Java里面如何进行工程级别的多线程编写
 * 1 多线程编程模板（套路）
 * 1.1  线程    操作    资源类
 * 1.2  高内聚  低耦合
 * 2 多线程编程模板（套路）
 * 2.1  判断
 * 2.2  干活
 * 2.3  通知
 */
public class NotifyWaitDemo {
    public static void main(String[] args) {
        ShareDataOne shareDataOne = new ShareDataOne();
        new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    shareDataOne.increment();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }, "AAA").start();

        new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    shareDataOne.decrement();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "BBB").start();
        new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    shareDataOne.increment();//+1
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "CCC").start();

        new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    shareDataOne.decrement();//-1
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "DDD").start();

    }
}
