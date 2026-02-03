package com.wf.a08集合.iterator;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* 迭代过程中不能修改集合元素，否则立即抛出异常   快速失败机制   ConcurrentModificationException异常 */
public class IteratorErrorTest {


    public static void main(String[] args) {

        //forEach();

        // 创建集合、添加元素的代码与前一个程序相同
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 获取books集合对应的迭代器
        Iterator it = books.iterator();
        while (it.hasNext()) {
            String book = (String) it.next();
            System.out.println(book);
            if (book.equals("疯狂Android讲义")) {
                // 使用Iterator迭代过程中，不可修改集合元素,下面代码引发异常 必须使用 it.remove();
                //it.remove();
                books.remove(book);
            }
        }
        System.out.println(books);
    }


    public static void forEach(){
        // 创建集合、添加元素的代码与前一个程序相同
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");

        books.forEach(item->{
            System.out.println(item);
            if (item.equals("疯狂Android讲义")) {
                books.remove(item);
            }
        });

        System.out.println(books);
    }
}
