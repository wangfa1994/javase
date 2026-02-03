package com.wf;

import java.util.ArrayList;
import java.util.List;

public class G1MixGCTest {



    private static List<byte[]> list   = new ArrayList<>();

    /**
     * -Xms128m -Xmx128m -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+UseG1GC -XX:+UnlockExperimentalVMOptions -XX:G1LogLevel=finest
     */
    public static void main(String[] args) throws InterruptedException {
        byte[] data = new byte[1024*256];

        for (int i = 0; i < 500; i++) {
            data = new byte[1024 * 256];
            list.add(new byte[1024 * 256]);
            Thread.sleep(100);
        }

    }
}
