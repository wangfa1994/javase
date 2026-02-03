package com.wf.a07.blockingqueue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable{

    private BlockingQueue<String> blockingQueue;

    public Producer(BlockingQueue<String> blockingQueue) {
        this.blockingQueue = blockingQueue;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {

            try {
                blockingQueue.put("element-"+i);
                System.out.println(Thread.currentThread().getName()+"生产者生产数据，目前共："+blockingQueue.size());
                Thread.sleep(1000);
            } catch (InterruptedException e) {

                e.printStackTrace();
            }

        }
    }
}
