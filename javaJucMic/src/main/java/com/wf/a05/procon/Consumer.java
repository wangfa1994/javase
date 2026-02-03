package com.wf.a05.procon;

import java.util.Queue;

public class Consumer implements Runnable{


    private Queue<String> bags;

    private int maxSize;

    public Consumer(Queue<String> bags, int maxSize) {
        this.bags = bags;
        this.maxSize = maxSize;
    }

    @Override
    public void run() {

        while (true){
            synchronized (bags){
                if (bags.isEmpty()) {
                    System.out.println("bags 为空");
                    try {
                        bags.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                String remove = bags.remove();
                System.out.println("消费者消费："+remove);
                bags.notify();
            }


        }
    }
}
