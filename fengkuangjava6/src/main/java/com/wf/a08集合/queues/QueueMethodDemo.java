package com.wf.a08集合.queues;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.NoSuchElementException;

/** Queue方法使用
 *  add offer remove poll  peek element
* */
public class QueueMethodDemo {

    public static void main(String[] args) {
        // 创建一个容量为2的有界队列
        Queue<Integer> queue = new ArrayBlockingQueue<>(2);

        System.out.println("--- 演示 add()抛出异常 vs offer()返回false ---");
        // 1. 使用 offer 添加元素
        System.out.println("offer(1): " + queue.offer(1)); // true
        System.out.println("offer(2): " + queue.offer(2)); // true
        System.out.println("队列已满，再次 offer(3): " + queue.offer(3)); // false，不会抛异常
        System.out.println("当前队列: " + queue);

        // 2. 使用 add 添加元素
        try {
            System.out.println("队列已满，尝试 add(4)...");
            queue.add(4); // 这行会抛出异常
        } catch (IllegalStateException e) {
            System.out.println("捕获到异常: " + e.getMessage());
        }
        System.out.println("当前队列: " + queue);

        System.out.println("\n--- 演示 remove()抛出异常 vs poll()返回null ---");
        // 3. 使用 poll 删除元素
        System.out.println("poll(): " + queue.poll()); // 1
        System.out.println("poll(): " + queue.poll()); // 2
        System.out.println("队列已空，再次 poll(): " + queue.poll()); // null，不会抛异常
        System.out.println("当前队列: " + queue);

        // 4. 使用 remove 删除元素
        try {
            System.out.println("队列已空，尝试 remove()...");
            queue.remove(); // 这行会抛出异常
        } catch (NoSuchElementException e) {
            System.out.println("捕获到异常: " + e.getMessage());
        }

        System.out.println("\n--- 演示 element()抛出异常 vs peek()返回null ---");
        // 5. 先添加一个元素用于演示
        queue.offer(100);
        System.out.println("当前队列: " + queue);
        System.out.println("peek(): " + queue.peek());     // 100
        System.out.println("element(): " + queue.element()); // 100
        System.out.println("查看后队列不变: " + queue);

        // 6. 清空队列后再次演示
        queue.poll();
        System.out.println("队列已空，peek(): " + queue.peek()); // null

        try {
            System.out.println("队列已空，尝试 element()...");
            queue.element(); // 这行会抛出异常
        } catch (NoSuchElementException e) {
            System.out.println("捕获到异常: " + e.getMessage());
        }
    }

    /*
    *   add  remove  element 三个方法在 AbstractQueue 进行了实现。利用了对应的 offer poll peek 三个不抛异常的方法，并且根据返回值进行了判断抛出异常
    *
    * */
}
