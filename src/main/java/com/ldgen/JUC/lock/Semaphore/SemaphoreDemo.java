package com.ldgen.JUC.lock.Semaphore;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/**
 * 模拟限流场景
 */
@Slf4j
public class SemaphoreDemo {
    /**
     * 同一时刻最多只允许有两个并发
     */
    private static final Semaphore semaphore = new Semaphore(2);
    /**
     * 线程池
     */
    private static final Executor executor = Executors.newFixedThreadPool(10);

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            executor.execute(() -> getProductInfo());
        }
    }

    public static String getProductInfo() {

        try {
            semaphore.acquire();//申请许可
            log.info("请求服务");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            semaphore.release(); //许可释放
        }
        return "返回商品详情信息";
    }

}
