package com.wf.a05.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class ConditionExampleWait implements  Runnable{

    private Lock lock;
    private Condition condition;
    public ConditionExampleWait(Lock lock, Condition condition){
        this.lock=lock;
        this.condition=condition;
    }

    @Override
    public void run() {
        System.out.println("ConditionExampleWait 开始进行获取锁然后await");
        try {
            lock.lock();
            condition.await();
            System.out.println("ConditionExampleWait await之后结束");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }finally {
            lock.unlock();
        }
    }
}