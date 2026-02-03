package com.wf.jvm;

public class RegionDemo {

    // -Xmx128M -XX:+UseG1GC -XX:+PrintGCTimeStamps -XX:+PrintGCDetails
    public static void main(String[] args) {

        byte[] bytes = new byte[1024*256];

        for (int i = 0; i < 100; i++) {
            byte[] data = new byte[1024*256];
            // byte[] data = new byte[1024*512]; 变成大对象了
        }

    }
}
