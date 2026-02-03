package com.wf.a04;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 咕泡学院，只为更好的你
 * 咕泡学院-Mic: 2082233439
 * http://www.gupaoedu.com
 **/
public class ReadWriteLockExample {


    // reentrantReadWriteLock通过readLock和writeLock把读和写的操作做了分离（读写分离的思想），从而减少了读操作带来的锁竞争
    private final ReadWriteLock readWriteLock=new ReentrantReadWriteLock();
    private final Lock readLock=readWriteLock.readLock();
    private final Lock writeLock=readWriteLock.writeLock();

    // 容器是不安全的
    private List<String> dataList=new ArrayList<>();

    // 包装新增方法
    public void add(String data)  {
        writeLock.lock();
        try {
            dataList.add(data);
        }finally {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            writeLock.unlock();
        }
    }
    // 包装获取方法
    public String get(int idx){
        readLock.lock();
        try{
            return dataList.get(idx);
        }finally {
//            readLock.unlock();
        }
    }

    /*
    *  允许多个线程同时调用get()方法，但是只要有任何一个线程在写，那么其他线程不管访问哪个方法都必须要阻塞，在读多写少的场景中，这种方式能够极大地提升程序的性能
    * ReentrantReadWriteLock就是这样一种锁，它的特性如下
    * 读/读不互斥，如果多个线程访问读方法，那么这些线程不会阻塞
    * 读/写互斥，如果有一个线程在访问读方法，另外一个线程要访问写方法，那么为了保证数据的一致性，调用写方法的线程要阻塞，反之也一样
    * 写/写互斥，如果多个线程同时访问写方法，则必须要按照互斥规则进行同步
    * */
    public static void main(String[] args) throws InterruptedException {
        ReadWriteLockExample example=new ReadWriteLockExample();
        new Thread(()->{
            example.add("xxx");
        },"tw1").start();
        Thread.sleep(1000);
        new Thread(()->{
            example.get(0);

        },"tr1").start();
        Thread.sleep(1000);

        new Thread(()->{
            example.add("xxxxxxyyyy");

        },"tw2").start();
        Thread.sleep(1000);

        new Thread(()->{
            example.get(0);
        },"tr2").start();

    }
}
