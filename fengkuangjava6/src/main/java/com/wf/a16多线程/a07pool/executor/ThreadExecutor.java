package com.wf.a16多线程.a07pool.executor;

import java.util.concurrent.Executor;

// 线程异步策略
public class ThreadExecutor implements Executor {
    @Override
    public void execute(Runnable command) {
        new Thread(command).start(); // 开启新线程进行执行
    }
}
