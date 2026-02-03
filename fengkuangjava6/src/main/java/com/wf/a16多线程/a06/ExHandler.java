package com.wf.a16多线程.a06;

// 定义自己的异常处理器
class MyExHandler implements Thread.UncaughtExceptionHandler {
    // 实现uncaughtException方法，该方法将处理线程的未处理异常
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println(t + " 线程出现了异常：" + e);
    }
}


/*
* java5 针对线程异常的增强
*
* 从Java 5开始，Java加强了线程的异常处理，如果线程执行过程中抛出了一个未处理异常，JVM在结束该线程之前会自动查找是否有对应的Thread.UncaughtExceptionHandler对象，
* 如果找到该处理器对象，则会调用该对象的uncaughtException（Thread t，Throwable e）方法来处理该异常。
* Thread.UncaughtExceptionHandler是Thread类的一个静态内部接口，该接口内只有一个方法：void uncaughtException（Thread t，Throwable e），
* 该方法中的t代表出现异常的线程，而e代表该线程抛出的异常
*
* Thread类提供了如下两个方法来设置异常处理器
*   setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler eh)：为该线程类的所有线程实例设置默认的异常处理器
*   setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler eh)：为指定的线程实例设置异常处理器
*
* */
public class ExHandler {
    public static void main(String[] args) {
        // 设置主线程的异常处理器
        Thread.currentThread().setUncaughtExceptionHandler(new MyExHandler());
        int a = 5 / 0;     //
        System.out.println("程序正常结束！");
    }
    /*
    * 异常处理器与通过catch捕获异常是不同的——当使用catch捕获异常时，异常不会向上传播给上一级调用者；
    * 但使用异常处理器对异常进行处理之后，异常依然会传播给上一级调用者
    *
    * */



}
