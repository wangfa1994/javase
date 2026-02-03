package com.wf.a08集合.lists;

import java.util.ArrayList;
import java.util.List;


class A {
    public boolean equals(Object obj) {
        return true;
    }
}

// List判断两个对象相等只要通过equals()方法比较返回true即可
public class ListTest2 {
    public static void main(String[] args) {
        List books = new ArrayList();
        books.add(new String("轻量级Java EE企业应用实战"));
        books.add(new String("疯狂Java讲义"));
        books.add(new String("疯狂Android讲义"));
        System.out.println(books);
        // 删除集合中A对象，将导致第一个元素被删除 , 这个能删除，是因为在删除的方法中使用了equals判定，如果强制返回了true，则任何都可以删除
        books.remove(new A());
        System.out.println(books);
        // 删除集合中A对象，再次删除集合中第一个元素
        books.remove(new A());     //
        System.out.println(books);
    }
}
