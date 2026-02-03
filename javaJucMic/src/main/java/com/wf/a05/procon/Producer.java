package com.wf.a05.procon;

import java.util.Queue;
import java.util.concurrent.TimeUnit;

public class Producer implements Runnable {
    private Queue<String> bags;

    private int maxSize;

    public Producer(Queue<String> bags, int maxSize) {
        this.bags = bags;
        this.maxSize = maxSize;
    }

    @Override
    public void run() {

       int i=0;
       while (true){
           i++;
           synchronized (bags){
               if(bags.size() == maxSize){
                   System.out.println("bags 满了");
                   try {
                       bags.wait(); // 满了阻塞
                   } catch (InterruptedException e) {
                       throw new RuntimeException(e);
                   }

               }

               try {
                   TimeUnit.SECONDS.sleep(1);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }

               System.out.println("生产者生产 bags："+i);
                bags.add("bag"+i);
                bags.notify(); // 生产了数据，可以消费了

           }
       }
    }
}