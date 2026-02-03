package com.wf;

public class G1YGCTest {

    /*
    * -Xms128m -Xmx128m -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+UseG1GC -XX:+UnlockExperimentalVMOptions -XX:G1LogLevel=finest
    * 解锁实验室选项 -XX:+UnlockExperimentalVMOptions -XX:G1LogLevel=finest
    *
    * 128m -> 5% -60%  ->  6.4M-75M
    *
    * 设置 -XX:MaxGCPauseMillis=1 可预测停顿时间之后，新生代的大小会变小，并且垃圾回收的次数会变多，这个是因为为了满足我们的时间
    * 没加之前执行一次垃圾，加之后执行了6次
     * */
    public static void main(String[] args) {

        // 一个region 1M 4个填满
        byte[] data  = new byte[1024*256];

        for (int i = 0; i < 100; i++) {
            data = new byte[1024*256];
        }
    }
}
