package com.wf.a08集合;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/*
* 古老的迭代器接口Enumeration
*  Enumeration接口是Iterator迭代器的“古老版本”，从JDK 1.0开始，Enumeration接口就已经存在了（Iterator从JDK 1.2才出现）
*
*  Vector（包括其子类Stack）、Hashtable两个集合类，以及另一个极少使用的BitSet，都是从JDK 1.0遗留下来的集合类，而Enumeration接口可用于遍历这些“古老”的集合类。
* 对于ArrayList、HashMap等集合类，不再支持使用Enumeration迭代器
* */
public class EnumerationTest {

    public static void main(String[] args) {
        Vector v = new Vector();
        v.add("疯狂Java讲义");
        v.add("轻量级Java EE企业应用实战");
        Hashtable scores = new Hashtable();
        scores.put("语文", 78);
        scores.put("数学", 88);

        Enumeration em = v.elements(); //
        while (em.hasMoreElements()) {
            System.out.println(em.nextElement());
        }

        Enumeration keyEm = scores.keys();
        while (keyEm.hasMoreElements()) { // 如果此迭代器还有剩下的元素，则返回true
            Object key = keyEm.nextElement(); //返回该迭代器的下一个元素，如果还有的话（否则抛出异常）
            System.out.println(key + "--->" + scores.get(key));
        }
    }
    /* 没有提供Iterator的remove()方法  */

}
