package com.wf.a08集合.lists;

import java.util.ArrayList;
import java.util.List;
/*
*  sort()和replaceAll()两个常用的默认方法
*
* */
public class ListTest3 {
    public static void main(String[] args) {
        List books = new ArrayList();
        // 向books集合中添加4个元素
        books.add(new String("轻量级Java EE企业应用实战"));
        books.add(new String("疯狂Java讲义"));
        books.add(new String("疯狂Android讲义"));
        books.add(new String("疯狂iOS讲义"));
        System.out.println(books);
        // 使用目标类型为Comparator的Lambda表达式对List集合排序，长度越大，字符串越大
        books.sort((o1, o2) -> ((String) o1).length() - ((String) o2).length());
        System.out.println(books);

        // 使用目标类型为UnaryOperator的Lambda表达式来替换集合中所有元素
        // 该Lambda表达式控制替换集合元素的规则：使用每个字符串的长度作为新的集合元素
        books.replaceAll(ele -> ((String) ele).length()); // 新增的replaceAll会替换原来的集合,通过逻辑把所有的元素都进行替换
        System.out.println(books); // 输出[7, 8, 11, 16]

       // Collections.sort(books,(o1, o2) -> ((String) o1).length() - ((String) o2).length());
    }
}
