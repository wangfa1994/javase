package com.wf.a01.daemon;

/**
 * 后台线程示例
 **/
public class DaemonThreadExample {

    public static void main(String[] args) throws InterruptedException {

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {

            System.out.println("JVM进程已结束");
            System.out.println("这里可以进行JVM退出之后的一些逻辑");

        })); // addShutdownHook 注册虚拟机的回调函数

        Thread thread = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("用户线程运行中...");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
        Thread.sleep(100);
        System.out.println("主线程执行完毕...");
    }
}
