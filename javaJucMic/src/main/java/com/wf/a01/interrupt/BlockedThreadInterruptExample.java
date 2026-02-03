package com.wf.a01.interrupt;

import java.util.concurrent.TimeUnit;

// 中断阻塞中的线程案例
/*
* 如果线程因为sleep()、Object.wait()等方法阻塞，而其他线程想通过interrupt()方法对该线程进行中断，那么这个线程必须先被唤醒，否则无法响应中断信号
* */
public class BlockedThreadInterruptExample extends Thread {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("while循环");
            try {
                TimeUnit.SECONDS.sleep(500);
                System.out.println("睡眠结束...");
            } catch (InterruptedException e) {
                System.out.println("抛出异常");
                System.out.println("接着处理逻辑啊，，但是怎么停止啊");
                System.out.println("下面的逻辑也都不执行了");
                Thread thread = Thread.currentThread();
                System.out.println("是否真的中断了："+thread.isInterrupted());
                thread.interrupt();  // 如果在线程抛出InterruptedException异常后，仍然要坚持中断，则再次调用Thread.currentThread().interrupt();即可，这样变成true，就可以退出了
            }
        }
        System.out.println("线程被中断");
    }

    public static void main(String[] args) throws InterruptedException {
        BlockedThreadInterruptExample blocked = new BlockedThreadInterruptExample();
        blocked.start();
        TimeUnit.MILLISECONDS.sleep(100);
        System.out.println("before:InterruptExample中断状态：" + blocked.isInterrupted());
        blocked.interrupt();
        System.out.println("after:InterruptExample中断状态：" + blocked.isInterrupted()); // 返回了 false
        Thread.sleep(10000);
        System.out.println("主线程结束");
    }
    /*
    *  执行代码，抛出异常，但是线程并没有结束，因为“线程被中断”这句话没有被打印出来，并且程序没有结束
    *  当调用interrupt()方法中断BlockedThreadInterruptExample线程时，该线程抛出了InterruptedException异常，说明interrupt()方法会先唤醒被阻塞的线程
    * 打印：中断前后的标识都是false，这是否意味着interrupt()方法无法处理这种情况呢？
    * 其实不是，这里仍然涉及中断权问题，当被阻塞的线程被其他线程使用interrupt()方法唤醒时，在抛出InterruptedException异常之前，会先把线程中断状态进行复位，也就是将中断标记变成false
    *
    * InterruptedException异常会被动触发线程复位，
    * Thread.interrupted()方法可以主动触发线程中断标识的复位
    *
    * 这样设计的目的，仍然是把线程中断的选择权交给正在运行的线程，我们可以在捕获的异常中实现一些后置操作，最终决定是否要中断该线程
    *
    * */
}
