package com.wf.a16多线程.a04;
 // 原始版线程同步案例 synchronized
public class DrawTest {

    public static void main(String[] args) throws InterruptedException {

        errorInvoke();
    }

    // 并发问题
    public static void errorInvoke(){
        // 创建一个账户
        Account acct = new Account("1234567", 1000);
        // 模拟两个线程对同一个账户取钱

        new DrawThread("甲", acct, 800).start();
        new DrawThread("乙", acct, 800).start();
    }


}
