package com.wf.a02;

import org.openjdk.jol.info.ClassLayout;

/**
 * 偏向锁示例
 *  -XX:BiasedLockingStartupDelay=0
 **/
public class BiasedLockExample {
    public static void main(String[] args) throws InterruptedException {
        BiasedLockExample example=new BiasedLockExample();
        System.out.println("加锁之前");
        System.out.println(ClassLayout.parseInstance(example).toPrintable());


        // Thread.sleep(6000);

        synchronized (example){
            System.out.println("加锁之后");
            System.out.println(ClassLayout.parseInstance(example).toPrintable());
        }
    }
}
