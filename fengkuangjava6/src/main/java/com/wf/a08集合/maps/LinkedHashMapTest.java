package com.wf.a08集合.maps;

import java.util.LinkedHashMap;

/*
*  LinkedHashMap 的使用
*
* LinkedHashMap使用双向链表来维护key-value对的顺序（key的顺序），该链表负责维护Map的迭代顺序，迭代顺序与key-value对的插入顺序保持一致
*
* LinkedHashMap需要维护元素的插入顺序，因此性能略低于HashMap的性能；但因为它以链表来维护内部顺序，所以在迭代访问Map里的全部元素时将有较好的性能
* */
public class LinkedHashMapTest {

    public static void main(String[] args) {
        LinkedHashMap scores = new LinkedHashMap();
        scores.put("语文", 80);
        scores.put("英文", 82);
        scores.put("数学", 76);
        // 调用forEach方法遍历scores里的所有key-value对
        scores.forEach((key, value) -> System.out.println(key + "-->" + value));
    }
}
