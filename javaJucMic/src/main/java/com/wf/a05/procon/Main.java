package com.wf.a05.procon;

import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Queue<String> bags = new LinkedList<>();

        int maxSize = 2;
        Producer producer = new Producer(bags,maxSize);
        Consumer consumer = new Consumer(bags,maxSize);

        new Thread(producer).start();
        Thread.sleep(1000);
        new Thread(consumer).start();
    }
}
