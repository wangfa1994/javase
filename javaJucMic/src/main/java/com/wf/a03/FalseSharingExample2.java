package com.wf.a03;

/** CPU高速缓存 缓存行 空间局部性原理 伪共享问题
 *
 * 通过创建多个线程并对共享对象的值进行修改，来模拟伪共享的问题
 *
 * 存在对齐
 **/
public class FalseSharingExample2 implements Runnable {
    public final static long ITERATIONS = 500L * 1000L * 100L;
    private int arrayIndex = 0;

    private static ValuePadding[] longs;

    public FalseSharingExample2(final int arrayIndex) {
        this.arrayIndex = arrayIndex;
    }

    public static void main(final String[] args) throws Exception {
        for (int i = 1; i < 10; i++) {
            System.gc();
            final long start = System.currentTimeMillis();
            runTestPadding(i);
            System.out.println(i + " Threads, duration = " + (System.currentTimeMillis() - start));
        }

    }

    private static void runTestPadding(int NUM_THREADS) throws InterruptedException {
        Thread[] threads = new Thread[NUM_THREADS];
        longs = new FalseSharingExample2.ValuePadding[NUM_THREADS];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = new FalseSharingExample2.ValuePadding();
        }
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new FalseSharingExample2(i));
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
            longs[arrayIndex].value = 0L;
        }
    }

    /* ValuePadding，针对成员变量value做了对齐填充，其中p1、p2、p3、p4、p5、p6、p7作为前置填充，p9、p10、p11、p12、p13、p14、p15作为后置填充。
    之所以要做前后置填充，就是为了使value不管在哪个位置，都能够保证它处于不同的缓存行中，避免出现伪共享问题
    做了缓存行填充的程序，其运行效率提高了近10倍
     */
    public final static class ValuePadding {
        protected long p1, p2, p3, p4, p5, p6, p7; // 前置填充
        protected volatile long value = 0L;
        protected long p9, p10, p11, p12, p13, p14, p15; //后置填充
    }

}

    /*public final static class ValueNoPadding {
        @Contended("group0")
        protected volatile long value = 0L;
        @Contended("group0")
        protected volatile long value1=0L;
        protected volatile long value2=0L;
    }*/
