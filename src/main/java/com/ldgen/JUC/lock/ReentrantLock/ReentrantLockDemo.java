package com.ldgen.JUC.lock.ReentrantLock;

import java.sql.Time;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 模拟抢票场景
 */
public class ReentrantLockDemo {

    private final ReentrantLock lock = new ReentrantLock();//默认非公平
    private static int tickets = 8; // 总票数

    /**
     *
     */
    public void buyTicket() {
        lock.lock();
        try {
            if (tickets > 0) {
                // 休眠10ms,模拟业务执行时间
                TimeUnit.MILLISECONDS.sleep(10);
                System.out.println(Thread.currentThread().getName() + "购买了第" + tickets-- + "张票");
            }
        } catch (Exception e) {
            System.out.println("票已经卖完了，" + Thread.currentThread().getName() + "抢票失败");
        } finally {
            lock.unlock();
        }
    }

}
