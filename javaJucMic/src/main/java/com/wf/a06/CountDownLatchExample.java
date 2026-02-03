package com.wf.a06;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch countDownLatch=new CountDownLatch(2);
        new Thread(new RelationService(countDownLatch)).start();
        new Thread(new RelationService(countDownLatch)).start();
        System.out.println("await开始"+System.currentTimeMillis());

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    System.out.println(Thread.currentThread().getName()+"开始阻塞");
                    countDownLatch.await();
                    // 重新启动一个线程也进行阻塞
                    System.out.println(Thread.currentThread().getName()+"await阻塞结束");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"A").start();

        countDownLatch.await();
        System.out.println("await结束"+System.currentTimeMillis());
    }
    static class RelationService implements Runnable{
        private CountDownLatch countDownLatch;
        public RelationService(CountDownLatch countDownLatch){
            this.countDownLatch=countDownLatch;
        }

        @Override
        public void run(){
            //doSomething
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(Thread.currentThread().getName()+"->done");
            countDownLatch.countDown(); //当前线程执行结束后进行计数器递减
            //continue other operation
        }
    }
}
