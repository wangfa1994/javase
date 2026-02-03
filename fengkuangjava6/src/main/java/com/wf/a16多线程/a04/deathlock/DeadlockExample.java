package com.wf.a16多线程.a04.deathlock;

// 死锁的简单形式
public class DeadlockExample {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1: Holding lock1...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
                System.out.println("Thread1: Waiting for lock2...");
                synchronized (lock2) {  // 这里会死锁
                    System.out.println("Thread1: Acquired lock2!");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2: Holding lock2...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
                System.out.println("Thread2: Waiting for lock1...");
                synchronized (lock1) {  // 这里会死锁
                    System.out.println("Thread2: Acquired lock1!");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    /*
    *  Java线程死锁的四个必要条件
    *  1. 互斥：synchronized方法和代码块创建的锁是互斥的。一个线程持有对象的监视器锁时，其他线程无法同时获取该锁
    *  2. 持有并等待 ： 线程在持有某个对象锁的同时，尝试获取另一个对象锁。
    *  3. 不可抢占： Java的synchronized锁是不可重入的（实际上是可重入的，但这里指不可被外部强制释放），且不能被其他线程强行抢占。只有持有锁的线程自己释放锁
    *  4. 循环等待：个线程形成环形依赖，每个线程都在等待下一个线程持有的锁。
    *
    * 打破死锁就是打破上述四个条件中的一个即可
    * 1. 破坏互斥：让资源可以被共享，基本不可能
    * 2. 破坏持有并等待：  要求进程在开始执行前一次性申请其所需的所有资源。如果无法全部满足，则一个也不分配。这样可以避免它在运行中途再去等待资源
    * 3. 破坏不可抢占 ： 如果一个进程请求一个无法立即获得的资源，它必须释放所有当前持有的资源，待以后需要时再重新申请
    * 4. 破坏循环等待 ： 对所有资源类型进行线性排序，并要求每个进程按递增顺序申请资源
    *
    *
    * */
}
