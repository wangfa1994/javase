package com.wf.a08集合.iterator;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/*
 * 遍历集合
 * */
public class EachCollectionTest {

    public static void main(String[] args) {

    }


    /* 1.5  的  for 循环  */
    public static void forEach() {
        // 创建一个集合
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 调用forEach()方法遍历集合
        for (Object book : books) {
            System.out.println("迭代集合元素：" + book);
        }
    }

    /* 普通的迭代器
     * */
    public static void iteratorWhileEach() {
        // 创建集合、添加元素的代码与前一个程序相同
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 获取books集合对应的迭代器
        Iterator it = books.iterator();
        while (it.hasNext()){
            Object next = it.next();
            System.out.println("迭代集合元素：" + next);
        }
    }



    /* 1.8的 for Each */
    public static void collectionEach() {
        // 创建一个集合
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 调用forEach()方法遍历集合
        books.forEach(obj -> System.out.println("迭代集合元素：" + obj));
    }

    /*java8 lambda 内部逻辑依然是while */
    public static void iteratorEach() {
        // 创建集合、添加元素的代码与前一个程序相同
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 获取books集合对应的迭代器
        Iterator it = books.iterator();
        // 使用Lambda表达式（目标类型是Comsumer）来遍历集合元素
        it.forEachRemaining(obj -> System.out.println("迭代集合元素：" + obj));
    }





}
