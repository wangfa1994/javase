package com.wf.a16多线程.a04.syncblock;


public class DrawTest {

    public static void main(String[] args) throws InterruptedException {

        synchronizedInvoke();
    }



    // 同步代码块
    public static void synchronizedInvoke(){
        // 创建一个账户
        Account acct = new Account("1234567", 1000);
        // 模拟两个线程对同一个账户取钱

        new SyncDrawThread("甲", acct, 800).start();
        new SyncDrawThread("乙", acct, 800).start();
    }
}
