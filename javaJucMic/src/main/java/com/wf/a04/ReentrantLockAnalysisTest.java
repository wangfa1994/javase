package com.wf.a04;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockAnalysisTest {

    public static void main(String[] args) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();

        Thread threadA  = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("线程A开始抢锁");
                reentrantLock.lock();
                try {
                    System.out.println("线程A开始模拟业务逻辑");
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println("线程A开始释放锁");
                reentrantLock.unlock();
            }
        },"A");

        Thread threadB  = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("线程B开始抢锁");
                reentrantLock.lock();
                try {
                    System.out.println("线程B开始模拟业务逻辑");
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("线程B开始释放锁");
                reentrantLock.unlock();
            }
        },"B");

        Thread threadC  = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("线程C开始抢锁");
                reentrantLock.lock();
                try {
                    System.out.println("线程C开始模拟业务逻辑");
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println("线程C开始释放锁");
                reentrantLock.unlock();
            }
        },"C");


        threadA.start();
        threadB.start();
        threadC.start();



       // TimeUnit.SECONDS.sleep(40000);
        System.out.println("begin do things");

    }
    
    
    public static void detail(){
        ReentrantLock reentrantLock = new ReentrantLock();
        // 创建ReentrantLock， 可以是公平和非公平的，默认为非公平的 ReentrantLock 存在一个变量Sync ,三个内部类 Sync ，FairSync，NonfairSync
        
        
        reentrantLock.lock();
        /**
         * public void lock() {
         *         sync.lock();
         *     }
         *
         * sync实际上是一个抽象的静态内部类，它通过继承AQS来实现重入锁的逻辑，AQS提供了线程的阻塞及唤醒功能，但它并不具备业务功能，
         * 所以在不同的同步场景中，sync会继承AQS来实现对应场景的功能
         *
         *
         * final void lock() {
         *             acquire(1);
         *         }
         *
         *
         *
         *
         * 
         */
        
        
    }
}