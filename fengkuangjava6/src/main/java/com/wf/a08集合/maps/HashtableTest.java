package com.wf.a08集合.maps;

import java.util.HashMap;
import java.util.Hashtable;

class A {
    int count;

    public A(int count) {
        this.count = count;
    }

    // 根据count的值来判断两个对象是否相等。
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (obj != null && obj.getClass() == A.class) {
            A a = (A) obj;
            return this.count == a.count;
        }
        return false;
    }

    // 根据count来计算hashCode值。
    public int hashCode() {
        return this.count;
    }
}

class B {
    // 重写equals()方法，B对象与任何对象通过equals()方法比较都返回true
    public boolean equals(Object obj) {
        return true;
    }
}


/**
 * HashMap、Hashtable判断两个value相等的标准更简单：只要两个对象通过equals()方法比较返回true即可
 */
public class HashtableTest {
    public static void main(String[] args) {
        hashTable();
        System.out.println("======");
        hashMap();
    }

    private static void hashTable() {
        Hashtable ht = new Hashtable();
        ht.put(new A(60000), "疯狂Java讲义");
        ht.put(new A(87563), "轻量级Java EE企业应用实战");
        ht.put(new A(1232), new B());
        System.out.println(ht);
        // 只要两个对象通过equals比较返回true，Hashtable就认为它们是相等的value。由于Hashtable中有一个B对象，它与任何对象通过equals比较都相等，所以下面输出true。
        System.out.println(ht.containsValue("测试字符串")); //  输出true  这个是拿map里面的值和传递的值做对比
        // 只要两个A对象的count相等，它们通过equals比较返回true，且hashCode相等
        // Hashtable即认为它们是相同的key，所以下面输出true。
        System.out.println(ht.containsKey(new A(87563)));   //  输出true
        // 下面语句可以删除最后一个key-value对
        ht.remove(new A(1232));    //
        System.out.println(ht);
    }

    private static void hashMap() {
        HashMap ht = new HashMap();
        ht.put(new A(60000), "疯狂Java讲义");
        ht.put(new A(87563), "轻量级Java EE企业应用实战");
        System.out.println(ht);
        // 只要两个对象通过equals比较返回true，Hashtable就认为它们是相等的value。由于Hashtable中有一个B对象，它与任何对象通过equals比较都相等，所以下面输出true。
        System.out.println(ht.containsValue(new B())); //  输出true  这个是拿传递的值和map里面的值做对比 ， 这个是他们的差别
        // 只要两个A对象的count相等，它们通过equals比较返回true，且hashCode相等
        // Hashtable即认为它们是相同的key，所以下面输出true。
        System.out.println(ht.containsKey(new A(87563)));   //  输出true

        System.out.println(ht);
    }
}
