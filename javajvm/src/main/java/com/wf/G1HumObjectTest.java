package com.wf;

public class G1HumObjectTest {

    public static void main(String[] args) throws InterruptedException {

        /**
         * -Xms128m -Xmx128m -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+UseG1GC
         *
         * -XX:G1HeapRegionSize=16M 添加region大小为16M，可以避免产生大对象，或者说大对象直接分配在新生代了
         *
         */

        byte[] data = new byte[1024*4096];

        for (int i = 0; i < 50; i++) {

            data = new byte[1024 * 4096];
        }

    }
}
