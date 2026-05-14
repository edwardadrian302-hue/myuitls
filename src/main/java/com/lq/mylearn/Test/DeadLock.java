package com.lq.mylearn.Test;

public class DeadLock {

	private Object lock1 = new Object();
	private Object lock2 = new Object();
	
	public void func1(){
		synchronized (lock1) {
			System.out.println(Thread.currentThread().getName()+"持有lock1,需要lock2");
			synchronized (lock2) {
				System.out.println(Thread.currentThread().getName()+"执行完毕");
			}
		}
	}
	
	public void func2(){
		synchronized (lock2) {
			System.out.println(Thread.currentThread().getName()+"持有lock2,需要lock1");
			synchronized (lock1) {
				System.out.println(Thread.currentThread().getName()+"执行完毕");
			}
		}
	}
	
	public static void main(String[] args) {
		DeadLock deadLock = new DeadLock();
		new Thread(new Runnable(){
			@Override
			public void run() {
				deadLock.func1();
			}
		}).start();
		new Thread(new Runnable(){
			@Override
			public void run() {
				deadLock.func2();
			}
		}).start();
	}
}