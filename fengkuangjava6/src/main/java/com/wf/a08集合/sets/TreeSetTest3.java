package com.wf.a08集合.sets;

import java.util.TreeSet;


/*
* 如果向TreeSet中添加一个可变对象后，并且后面程序修改了该可变对象的实例变量，这将导致它与其他对象的大小顺序发生了改变，
但TreeSet不会再次调整它们的顺序，甚至可能导致TreeSet中保存的这两个对象通过compareTo(Object obj)方法比较返回0
*
*
* */
class R1 implements Comparable {
    int count;

    public R1(int count) {
        this.count = count;
    }

    public String toString() {
        return "R1[count:" + count + "]";
    }

    // 重写equals方法，根据count来判断是否相等
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == R1.class) {
            R1 R1 = (R1) obj;
            return R1.count == this.count;
        }
        return false;
    }

    // 重写compareTo方法，根据count来比较大小
    public int compareTo(Object obj) {
        R1 R1 = (R1) obj;
        return count > R1.count ? 1 :
                count < R1.count ? -1 : 0;
    }
}

public class TreeSetTest3 {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();
        ts.add(new R1(5));
        ts.add(new R1(-3));
        ts.add(new R1(9));
        ts.add(new R1(-2));
        // 打印TreeSet集合，集合元素是有序排列的
        System.out.println(ts);    // 1
        // 取出第一个元素
        R1 first = (R1) ts.first();
        System.out.println("取出的第一个元素为:"+first);
        // 对第一个元素的count赋值
        first.count = 20;
        // 取出最后一个元素
        R1 last = (R1) ts.last();
        // 对最后一个元素的count赋值，与第二个元素的count相同
        last.count = -2;
        // 再次输出将看到TreeSet里的元素处于无序状态，且有重复元素
        System.out.println(ts);   // 2
        // 删除实例变量被改变的元素，删除失败
        System.out.println(ts.remove(new R1(-2)));   // 3
        System.out.println(ts);
        // 删除实例变量没有被改变的元素，删除成功
        System.out.println(ts.remove(new R1(5)));    // 4
        System.out.println(ts);
    }

    /*
    * 一旦改变了TreeSet集合里可变元素的实例变量，当再试图删除该对象时，TreeSet也会删除失败（甚至集合中原有的、实例变量没被修改但与修改后元素相等的元素也无法删除）
    * 所以在上面程序的3号代码处，删除count为-2的R对象时，没有任何元素被删除；程序执行4号代码时，可以看到删除了count为5的R对象，这表明TreeSet可以删除没有被修改实例变量、
    * 且不与其他被修改实例变量的对象重复的对象
    *
    * 当删除一个正常的元素之后，TreeSet会对集合中的元素重新索引，
    * */
}

