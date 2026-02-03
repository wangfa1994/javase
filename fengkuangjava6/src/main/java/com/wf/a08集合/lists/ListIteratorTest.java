package com.wf.a08集合.lists;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/*ListIterator相比 Iterator 增加了添加元素和向前迭代的功能
*
*
* previous()  返回该迭代器的上一个元素  terator只能向后元素
* add(Object o)：在指定位置插入一个元素   Iterator只能删除元素
* hasPrevious()：返回该迭代器关联的集合是否还有
* */
public class ListIteratorTest {
    public static void main(String[] args) {
        String[] books = {"疯狂Java讲义", "疯狂iOS讲义", "轻量级Java EE企业应用实战"};
        List bookList = new ArrayList();
        for (int i = 0; i < books.length; i++) {
            bookList.add(books[i]);
        }
        ListIterator lit = bookList.listIterator();
        while (lit.hasNext()) {
            System.out.println(lit.next());
            lit.add("-------添加分隔符-------");
        }
        System.out.println("=======下面开始反向迭代=======");
        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }


}

