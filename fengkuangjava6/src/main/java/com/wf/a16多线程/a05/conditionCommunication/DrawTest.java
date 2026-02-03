package com.wf.a16多线程.a05.conditionCommunication;


/*
*  系统中有两个线程，这两个线程分别代表存款者和取钱者,
* 现在假设系统有一种特殊的要求，系统要求存款者和取钱者不断地重复存款、取钱的动作，
* 而且要求每当存款者将钱存入指定账户后，取钱者就立即取出该笔钱。
* 不允许存款者连续两次存钱，也不允许取钱者连续两次取钱
*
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
    *1. await()：类似于隐式同步监视器上的wait()方法，导致当前线程等待，直到其他线程调用该Condition的signal()方法或signalAll()方法来唤醒该线程。
    * 2. signal()：唤醒在此Lock对象上等待的单个线程。如果所有线程都在该Lock对象上等待，则会选择唤醒其中一个线程。选择是任意性的。只有当前线程放弃对该Lock对象的锁定后（使用await()方法），才可以执行被唤醒的线程。
    * 3. signalAll()：唤醒在此Lock对象上等待的所有线程。只有当前线程放弃对该Lock对象的锁定后，才可以执行被唤醒的线程
    *
    *
    * */
}
