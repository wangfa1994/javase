package com.wf.a16多线程.a06;

class MyThread extends Thread {
    // 提供指定线程名的构造器
    public MyThread(String name) {
        super(name);
    }

    // 提供指定线程名、线程组的构造器
    public MyThread(ThreadGroup group, String name) {
        super(group, name);
    }

    public void run() {
        for (int i = 0; i < 20; i++) {
            System.out.println(getName() + " 线程的i变量" + i);
        }
    }
}

/*
*  Java使用ThreadGroup来表示线程组，它可以对一批线程进行分类管理，Java允许程序直接对线程组进行控制。
* 对线程组的控制相当于同时控制这批线程。用户创建的所有线程都属于指定线程组，如果程序没有显式指定线程属于哪个线程组，则该线程属于默认线程组。
* 在默认情况下，子线程和创建它的父线程处于同一个线程组内，例如A线程创建了B线程，并且没有指定B线程的线程组，则B线程属于A线程所在的线程组
*
* 一旦某个线程加入了指定线程组之后，该线程将一直属于该线程组，直到该线程死亡，线程运行中途不能改变它所属的线程组
*
* */
// 线程组
public class ThreadGroupTest {

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        // 获取主线程所在的线程组，这是所有线程默认的线程组
        ThreadGroup mainGroup = Thread.currentThread().getThreadGroup();
        System.out.println("主线程组的名字：" + mainGroup.getName());
        System.out.println("主线程组是否是后台线程组：" + mainGroup.isDaemon());
        new MyThread("主线程组的线程").start();
        ThreadGroup tg = new ThreadGroup("新线程组");
        tg.setDaemon(true);
        System.out.println("tg线程组是否是后台线程组：" + tg.isDaemon());
        MyThread tt = new MyThread(tg, "tg组的线程甲");
        tt.start();
        new MyThread(tg, "tg组的线程乙").start();
    }

    /* ThreadGroup类提供了如下几个常用的方法来操作整个线程组里的所有线程
    * int activeCount()：返回此线程组中活动线程的数目
    * interrupt()：中断此线程组中的所有线程
    * isDaemon()：判断该线程组是否是后台线程组     java16 删除了这个方法
    * setDaemon(boolean daemon)：把该线程组设置成后台线程组。后台线程组具有一个特征——当后台线程组的最后一个线程执行结束或最后一个线程被销毁后，后台线程组将自动销毁
    * setMaxPriority(int pri)：设置线程组的最高优先级
    *
    *
    * ThreadGroup.实现了Thread.UncaughtExceptionHandler 存在默认的线程组异常处理java.lang.ThreadGroup.uncaughtException()
    *
    * 1.如果该线程实例所属的线程类有默认的异常处理器（由setDefaultUncaughtExceptionHandler()方法设置的异常处理器），那么就调用该异常处理器来处理该异常
    * 1.否则的话获取线程所在的线程组，执行线程组的异常处理器，如果该线程组有父线程组，则调用父线程组的uncaughtException()方法来处理该异常
    * 2. 在没有父线程组的情况下，会调用线程类的异常处理器进行处理
    * 3.如果该异常对象是ThreadDeath的对象，则不做任何处理；否则，将异常跟踪栈的信息打印到System.err错误输出流，并结束该线程
    *
    *
    * */
}
