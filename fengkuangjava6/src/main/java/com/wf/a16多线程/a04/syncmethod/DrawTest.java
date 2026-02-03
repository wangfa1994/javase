package com.wf.a16多线程.a04.syncmethod;

public class DrawTest {

    public static void main(String[] args) throws InterruptedException {

        // 创建一个账户
        Account acct = new Account("1234567", 1000);
        // 模拟两个线程对同一个账户取钱

        new DrawThread("甲", acct, 800).start();
        new DrawThread("乙", acct, 800).start();
    }


}
