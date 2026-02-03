package com.wf.a01.interrupt;

import java.util.concurrent.TimeUnit;

// 运行中的线程中断
public class InterruptTest extends Thread{
    @Override
    public void run() {
        int i=0;
        while(!Thread.currentThread().isInterrupted()){
            i++;
        }
        System.out.println("线程已被中断,i="+i);


        System.out.println("使用Thread.interrupted进行复位之前,查看中断标志："+Thread.currentThread().isInterrupted());
        Thread.interrupted();
        System.out.println("使用Thread.interrupted进行复位之后,查看中断标志："+Thread.currentThread().isInterrupted());
        // Thread.interrupted()方法可以主动触发线程中断标识的复位 ，这样的设计目的是把线程中断的选择权交给正在运行的线程
    }

    public static void main(String[] args) throws InterruptedException {
        InterruptTest interruptExample=new InterruptTest();
        interruptExample.start();
        TimeUnit.SECONDS.sleep(1);
        System.out.println("before:InterruptExample中断状态："+interruptExample.isInterrupted());
        interruptExample.interrupt();
        System.out.println("after:InterruptExample中断状态："+interruptExample.isInterrupted()); // 返回true
    }
    /*
    * interrupt()方法并没有武断地把运行中的线程停止，而是通过传递标识的方式让运行的线程自己决定是否停止。
    * 这意味着该线程在收到该信号后，可以继续把run()方法中的指令运行完成，最后让run()方法安全执行结束，完成线程的中断功能
    *
    * 正常运行的情况下，中断标志被设置了ture。
    * */
}
