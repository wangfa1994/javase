package com.wf.a06;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {

    public static void main(String[] args) {

        /*CyclicBarrier barrier = new CyclicBarrier(parties, new Runnable() {
            @Override
            public void run() {
                System.out.println("所有线程执行完毕，继续处理其他任务");
            }
        });*/

        int parties = 4;
        CyclicBarrier barrier = new CyclicBarrier(parties);
        for (int i = 0; i < 4; i++) { // 线程数量一定要严格保证CyclicBarrier构造器的数量
            new ImportDataTask(barrier).start();
        }
    }
    static class ImportDataTask extends Thread{
        private CyclicBarrier cyclicBarrier;
        public ImportDataTask(CyclicBarrier cyclicBarrier) {
            this.cyclicBarrier = cyclicBarrier;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                System.out.println("线程"+Thread.currentThread().getName()+"数据导入完成，等待其他线程");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            try {
                cyclicBarrier.await(); //将其等待
                System.out.println("一批结束之后可以继续执行相关逻辑");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
