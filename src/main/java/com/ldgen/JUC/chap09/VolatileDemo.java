package com.ldgen.JUC.chap09;

public class VolatileDemo {

    private  static volatile Integer flag =0;

    public static void main(String[] args) throws InterruptedException {
        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("我是子线程工作内存flag的值：" + flag);
                while (flag == 1) {
                    System.out.println("子线程操作结束..." + flag);
                }
            }
        }).start();

        Thread.sleep(500);
        flag =2;
        System.out.println("我是主线程工作内存flag的值：" + flag);
    }
}
