package com.wf.a05.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ReentrantLock reentrantLock = new ReentrantLock();
        Condition condition = reentrantLock.newCondition();
        ConditionExampleWait conditionExampleWait = new ConditionExampleWait(reentrantLock, condition);
        ConditionExampleSignal conditionExampleSignal = new ConditionExampleSignal(reentrantLock,condition);

        new Thread(conditionExampleWait).start();
        Thread.sleep(100);
        new Thread(conditionExampleSignal).start();
    }
}
