package com.wf.a16多线程.a07pool.executor;

import java.util.concurrent.Executor;

// 简单同步策略
public class SimpleExecutor implements Executor {
    @Override
    public void execute(Runnable command) {
        command.run(); // 同步执行策略
    }
}

