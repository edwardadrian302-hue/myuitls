package com.lq.mylearn.lock;

public class DeathLock{

    private static String name = "1";
    private static String pwd = "2";


    public static void main(String[] args) {
        Thread thread1 = new Thread(){
            @Override
            public void run() {
                synchronized (name){
                    try {
                        sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    synchronized (pwd){
                        System.out.println("线程1执行");
                    }
                }
            }
        };

        Thread thread2 = new Thread(){
            @Override
            public void run() {
                synchronized (pwd){
                    try {
                        sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    synchronized (name){
                        System.out.println("线程2执行");
                    }
                }
            }
        };

        thread1.start();
        thread2.start();
    }
}
