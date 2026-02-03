package com.wf.a08集合.queues;

import java.util.ArrayDeque;


/*
  Deque 接口的实现类ArrayDeque
  ArrayDeque  当成队列使用，先进先出
  Deque接口是Queue接口的子接口

  Deque不仅可以当成双端队列使用，而且可以被当成栈来使用，因为该类里还包含了pop（出栈）、push（入栈）两个方法

  ArrayDeque  是 Deque的典型实现 基于数组实现的双端队列,会自动扩容，默认16大小

 */
public class ArrayDequeQueueTest {

    //    当成队列使用
    public static void main(String[] args) {
        ArrayDeque queue = new ArrayDeque(1);
        // 依次将三个元素加入队列
        queue.offer("疯狂Java讲义");
        queue.offer("轻量级Java EE企业应用实战");
        queue.offer("疯狂Android讲义");
        // 输出：[疯狂Java讲义, 轻量级Java EE企业应用实战, 疯狂Android讲义]
        System.out.println(queue);
        // 访问队列头部的元素，但并不将其poll出队列"栈"，输出：疯狂Java讲义
        System.out.println(queue.peek());
        // 依然输出：[疯狂Java讲义, 轻量级Java EE企业应用实战, 疯狂Android讲义]
        System.out.println(queue);
        // poll出第一个元素，输出：疯狂Java讲义
        System.out.println(queue.poll());
        // 输出：[轻量级Java EE企业应用实战, 疯狂Android讲义]
        System.out.println(queue);
    }

    /*
     *  Deque接口里定义了一些双端队列的方法，这些方法允许从两端来操作队列的元素
     * 1. void addFirst(Object e)：将指定元素插入该双端队列的开头
     * 2. void addLast(Object e)：将指定元素插入该双端队列的末尾
     * 3. Iterator descendingIterator()：返回该双端队列对应的迭代器，该迭代器将以逆向顺序来迭代队列中的元素
     * 4. Object getFirst()：获取但不删除双端队列的第一个元素。
     * 5. Object getLast()：获取但不删除双端队列的最后一个元素
     * 6. boolean offerFirst(Object e)：将指定元素插入该双端队列的开头
     * 7. boolean offerLast(Object e)：将指定元素插入该双端队列的末尾
     * 8. Object peekFirst()：获取但不删除该双端队列的第一个元素；如果此双端队列为空，则返回null
     * 9. Object peekLast()：获取但不删除该双端队列的最后一个元素；如果此双端队列为空，则返回null
     * 10. Object pollFirst()：获取并删除该双端队列的第一个元素；如果此双端队列为空，则返回null
     * 11. Object pollLast()：获取并删除该双端队列的最后一个元素；如果此双端队列为空，则返回null
     * 12. Object pop()（栈方法）：pop出该双端队列所表示的栈的栈顶元素。底层包装的removeFirst()
     * 13. void push(Object e)（栈方法）：将一个元素push进该双端队列所表示的栈的栈顶。相当于addFirst（e）
     * 14. Object removeFirst()：获取并删除该双端队列的第一个元素
     * 15. Object removeFirstOccurrence(Object o)：删除该双端队列的第一次出现的元素o
     * 16. Object removeLast()：获取并删除该双端队列的最后一个元素
     * 17. boolean removeLastOccurrence(Object o)：删除该双端队列的最后一次出现的元素o
     * */
}
