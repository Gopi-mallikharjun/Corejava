package com.multithreading;

public class TestThreadDemo2 extends Thread {

	public static void main(String[] args) {
		System.out.println("Main method started !! ");

		System.out.println(Thread.currentThread());
		TestThreadDemo2 t2 = new TestThreadDemo2();
		t2.start();

		for (int i = 0; i <= 20; i++) {
			System.out.println("Main : " + i);
		}
	}

	@Override
	public void run() {
		for (int i = 0; i <= 20; i++) {
			System.out.println("hello : " + i);
		}
	}

}
