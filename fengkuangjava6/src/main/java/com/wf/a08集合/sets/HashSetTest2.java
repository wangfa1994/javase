package com.wf.a08集合.sets;

import java.util.HashSet;
import java.util.Iterator;


/*
重写hashcode方法的一般步骤
1. 把对象内每个有意义的实例变量(每个参与equals方法比较标准的实例变量)都计算出一个int类型的hashcode值。
2. 用第一步计算出来的多个hashcode值组合计算出一个hashcode值返回
*
* */
class R {
    int count;

    public R(int count) {
        this.count = count;
    }

    public String toString() {
        return "R[count:" + count + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj != null && obj.getClass() == R.class) {
            R r = (R) obj;
            return this.count == r.count;
        }
        return false;
    }

    public int hashCode() {

        return this.count; //

    }
}

/*
    当程序把可变对象添加到HashSet中之后，不要再去修改该集合元素中参与计算hashCode()、equals()的实例变量，否则将会导致HashSet无法正确操作这些集合元素
*
*示例：向HashSet中添加一个可变对象后，后面程序修改了该可变对象的实例变量，则可能导致它与集合中的其他元素相同（即两个对象通过equals()方法比较返回true，两个对象的hashCode值也相等），这就有可能导致HashSet中包含两个相同的对象
* */
public class HashSetTest2 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(new R(5));
        hs.add(new R(-3));
        hs.add(new R(9));
        hs.add(new R(-2));
        // 打印HashSet集合，集合元素没有重复
        System.out.println(hs);
        // 取出第一个元素
        Iterator it = hs.iterator();
        R first = (R) it.next();
        System.out.println("第一个对象为:"+first);
        // 为第一个元素的count实例变量赋值
        first.count = -3;     // ①
        // 再次输出HashSet集合，集合元素有重复元素，此时HashSet已经混乱了
        System.out.println(hs);
        // 删除count为-3的R对象， HashSet会计算出该对象的hashCode值，从而找出该对象在集合中的保存位置，
        // 然后把此处的对象与count为-3的R对象通过equals()方法进行比较，如果相等则删除该对象
        hs.remove(new R(-3));
        // 可以看到被删除了一个R元素 ，第1个元素实际上保存在count为-2的R对象对应的位置，所以只会删除一个
        System.out.println(hs);
        System.out.println("hs是否包含count为-3的R对象？" + hs.contains(new R(-3))); // 输出false
        System.out.println("hs是否包含count为-2的R对象？" + hs.contains(new R(-2))); // 输出false -2的对象没了？ 不能准确访问该元素
    }
    /*
    *  当向HashSet中添加可变对象时，必须十分小心。如果修改HashSet集合中的对象，有可能导致该对象与集合中的其他对象相等，从而导致HashSet无法准确访问该对象
    * */


}
