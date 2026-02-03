package com.wf.a16多线程.a05.threadCommunication;


/*
*  系统中有两个线程，这两个线程分别代表存款者和取钱者,
* 现在假设系统有一种特殊的要求，系统要求存款者和取钱者不断地重复存款、取钱的动作，
* 而且要求每当存款者将钱存入指定账户后，取钱者就立即取出该笔钱。
* 不允许存款者连续两次存钱，也不允许取钱者连续两次取钱
*
* 为了实现这种功能，可以借助于Object类提供的wait()、notify()和notifyAll()三个方法，
* 这三个方法并不属于Thread类，而是属于Object类。但这三个方法必须由同步监视器对象来调用
* 1. 对于使用synchronized修饰的同步方法，因为该类的默认实例（this）就是同步监视器，所以可以在同步方法中直接调用这三个方法
* 2. 对于使用synchronized修饰的同步代码块，同步监视器是synchronized后括号里的对象，所以必须使用该对象调用这三个方法
*
* */
public class DrawTest {

    public static void main(String[] args)
    {
        // 创建一个账户
        Account acct = new Account("1234567" , 0);
        new DrawThread("取钱者" , acct , 800).start();
        new DepositThread("存款者甲" , acct , 800).start();
        new DepositThread("存款者乙" , acct , 800).start();
        new DepositThread("存款者丙" , acct , 800).start();
    }

    /*
    * 1. wait()：导致当前线程等待，直到其他线程调用该同步监视器的notify()方法或notifyAll()方法来唤醒该线程，调用wait()方法的当前线程会释放对该同步监视器的锁定
    * 2. notify()：唤醒在此同步监视器上等待的单个线程。如果所有线程都在此同步监视器上等待，则会选择唤醒其中一个线程。选择是任意性的。只有当前线程放弃对该同步监视器的锁定后（使用wait()方法），才可以执行被唤醒的线程
    * 3. notifyAll()：唤醒在此同步监视器上等待的所有线程，只有当前线程放弃对该同步监视器的锁定后，才可以执行被唤醒的线程。
    *
    *
    * */
}
