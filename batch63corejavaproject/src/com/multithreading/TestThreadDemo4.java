package com.multithreading;

public class TestThreadDemo4 implements Runnable {

	public static void main(String[] args) {
		System.out.println("Main method started ");
		System.out.println(Thread.currentThread());
		TestThreadDemo4 r = new TestThreadDemo4();
		Thread t = new Thread(r);
		t.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("Main : " + i);
		}
		System.out.println("Main method ended ");

	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 10; i++) {
			System.out.println("run : " + i);
		}

	}

}
