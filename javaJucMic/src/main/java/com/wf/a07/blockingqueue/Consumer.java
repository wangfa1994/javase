package com.wf.a07.blockingqueue;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable{

    private BlockingQueue<String> blockingQueue;
    public Consumer(BlockingQueue<String> blockingQueue) {
        this.blockingQueue = blockingQueue;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {

            try {
                String take = blockingQueue.take();
                System.out.println(Thread.currentThread().getName()+"消费者消费数据"+take+"目前还剩："+blockingQueue.size());
                Thread.sleep(1000);
            } catch (InterruptedException e) {

                e.printStackTrace();
            }

        }
    }
}
