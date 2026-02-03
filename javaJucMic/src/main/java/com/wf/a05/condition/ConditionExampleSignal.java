package com.wf.a05.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class ConditionExampleSignal  implements  Runnable{

    private Lock lock;
    private Condition condition;
    public ConditionExampleSignal(Lock lock, Condition condition){
        this.lock=lock;
        this.condition=condition;
    }

    @Override
    public void run() {
        System.out.println("ConditionExampleSignal 开始进行获取锁然后signal");
        try {
            lock.lock();
            condition.signal();
            System.out.println("ConditionExampleSignal signal之后结束");
        }finally {
            lock.unlock();
        }
    }
}
