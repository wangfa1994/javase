package com.wf.jvm;

public class MinorGc {

    private static int size = 1024*256; //0.25M  8M/0.25M = 32次 垃圾回收


    // -XX:+PrintGCDetails -XX:+PrintGCDateStamps -XX:+PrintGCCause
    public static void main(String[] args) {
        for (int i = 0; i < 25; i++) {
            byte[] bytes = new byte[size];
        }
    }
    /*
    *  堆空间 20M
    *  新生代 10M 老年代 10M
    *  伊甸区 8M S0 S1 各1M
    *
    * 8M/0.25M = 32次 垃圾回收 但是会提前触发
    *
    * */

    /**
     * -Xms20M
     * -Xmx20M
     * -XX:NewSize=10M
     * -XX:MaxNewSize=10M
     * -XX:+PrintGCDetails
     * -XX:+PrintGCDateStamps
     * -XX:+UseParallelGC
     */

}
