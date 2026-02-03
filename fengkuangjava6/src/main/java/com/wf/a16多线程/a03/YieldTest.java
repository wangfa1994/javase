package com.wf.a16多线程.a03;

import java.io.PrintStream;

public class YieldTest extends Thread {
    public YieldTest(String var1) {
        super(var1);
    }

    public void run() {
        for(int i = 0;  i< 50; ++i) {
            PrintStream printStream = System.out;
            String threadName = this.getName();
            printStream.println(threadName + "  " + i);
            if (i == 20) {
                Thread.yield();
            }
        }

    }

    public static void main(String[] var0) throws Exception {
        YieldTest var1 = new YieldTest("高级");
        var1.setPriority(10);
        var1.start();
        YieldTest var2 = new YieldTest("低级");
        var2.setPriority(1);
        var2.start();
    }
}
