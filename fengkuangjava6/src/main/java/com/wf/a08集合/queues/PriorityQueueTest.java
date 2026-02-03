package com.wf.a08集合.queues;

import java.util.PriorityQueue;

// Queue接口的 PriorityQueue 类的使用
public class PriorityQueueTest {

    public static void main(String[] args) {

        PriorityQueue pq = new PriorityQueue();
        // pq.offer(new Person()); 报错，元素没有排序
        // System.out.println(pq.element());
        // System.out.println(pq.peek());
        // 下面代码依次向pq中加入四个元素
        pq.offer(6);
        pq.offer(-3);
        pq.offer(20);
        pq.offer(18);
        // 输出pq队列，并不是按元素的加入顺序排列
        System.out.println(pq); // 输出[-3, 6, 20, 18]  队列里的元素并没有很好地按大小进行排序,这只是受到PriorityQueue的toString()方法的返回值的影响
        // 访问队列第一个元素，其实就是队列中最小的元素：-3
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll()); // 调用可以看到hi按照从小到大的顺序移除队列


    }

    /*PriorityQueue是一个比较标准的队列实现类，而不是绝对标准的队列实现，
    是因为PriorityQueue保存队列元素的顺序并不是按加入队列的顺序，而是按队列元素的大小进行重新排序。
    因此当调用peek()方法或者poll()方法取出队列中的元素时，并不是取出最先进入队列的元素，而是取出队列中最小的元素.

    从这个意义上来看，PriorityQueue已经违反了队列的最基本规则：先进先出FIFO

    PriorityQueue不允许插入null元素, 它还需要对队列元素进行排序，PriorityQueue的元素有两种排序方式自然排序和定制排序

    *
    * */

    static class Person{
        private String name;

    }
}


