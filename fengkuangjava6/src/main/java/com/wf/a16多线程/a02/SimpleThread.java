package com.wf.a16多线程.a02;

// 通过继承Thread类来创建线程类
public class SimpleThread extends Thread {
    private int i;

    @Override
    // 重写run方法，run方法的方法体就是线程执行体
    public void run() {
        System.out.println("开始运行run：" + Thread.currentThread().getName());
    }

    public static void main(String[] args) {

        // 创建、并启动第一条线程
        SimpleThread firstThread = new SimpleThread();
        firstThread.run();

        firstThread.start();

    }
}
