package com.wf.a03;

/** CPU高速缓存 缓存行 空间局部性原理 伪共享问题
 *
 * 通过创建多个线程并对共享对象的值进行修改，来模拟伪共享的问题
 *
 * 没有对齐 明显低于 FalseSharingExample2 的对齐
 **/
public class FalseSharingExample implements Runnable{
    public final static long ITERATIONS = 500L * 1000L * 100L;
    private int arrayIndex = 0;

    private static ValueNoPadding[] longsN;
    public FalseSharingExample(final int arrayIndex) {
        this.arrayIndex = arrayIndex;
    }

    public static void main(final String[] args) throws Exception {
        for(int i = 1; i < 10; i++){
            System.gc();
            final long start = System.currentTimeMillis();
            runTestNoPadding(i);
            System.out.println(i + " Threads, duration = " + (System.currentTimeMillis() - start));
        }

    }

    private static void runTestNoPadding(int NUM_THREADS) throws InterruptedException {
        Thread[] threads = new Thread[NUM_THREADS];
        longsN = new ValueNoPadding[NUM_THREADS];
        for (int i = 0; i < longsN.length; i++) {
            longsN[i] = new ValueNoPadding();
        }
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new FalseSharingExample(i));
        }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

    }

    @Override
    public void run() {
        long i = ITERATIONS + 1;
        while (0 != --i) {
            longsN[arrayIndex].value = 0L;
        }
    }


    /* 没有做对齐填充  效率*/
    public final static class ValueNoPadding {
        protected volatile long value = 0L;
    }

    // 1.8 的注解添加
    /*public final static class ValueNoPadding {
        @Contended("group0")
        protected volatile long value = 0L;
        @Contended("group0")
        protected volatile long value1=0L;

        protected volatile long value2=0L;
    }*/
}
