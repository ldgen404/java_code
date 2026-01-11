package com.ldgen.JUC.chap01;

import java.util.concurrent.TimeUnit;

class Phone{

    public static synchronized void sendSms(){
        //sleep()不释放锁。
        try {
            TimeUnit.MILLISECONDS.sleep(4000);} catch (InterruptedException e) {e.printStackTrace();}
        System.out.println(Thread.currentThread().getName()+ " sendSms");
    }

    public void sendEmail(){
        System.out.println(Thread.currentThread().getName()+ " sendEmail");
    }

    public void hello(){
        System.out.println(Thread.currentThread().getName()+ " hello");
    }

}
public class Lock8 {
    public static void main(String[] args) {

    }
}
