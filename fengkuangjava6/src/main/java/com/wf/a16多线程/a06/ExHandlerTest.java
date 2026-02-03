package com.wf.a16多线程.a06;

class CustomerExHandler implements Thread.UncaughtExceptionHandler {
    // 实现uncaughtException方法，该方法将处理线程的未处理异常
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println(t + " 线程出现了异常：" + e);
    }
}
public class ExHandlerTest {

    public static void main(String[] args) throws InterruptedException {

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("进入线程"+Thread.currentThread().getName());
                int a = 5 / 0;     //
            }
        });

        // 设置异常处理器
        thread.setUncaughtExceptionHandler(new MyExHandler());
        ThreadGroup threadGroup = thread.getThreadGroup(); //
         // threadGroup.uncaughtException(); //打断点看谁先执行

        thread.start();

        Thread.sleep(1000);
        System.out.println("程序正常结束！");
    }
}
