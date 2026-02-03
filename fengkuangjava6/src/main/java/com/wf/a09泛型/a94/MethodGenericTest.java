package com.wf.a09泛型.a94;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MethodGenericTest {
}


 class ErrorTest {
    // 声明一个泛型方法，该泛型方法中带一个T泛型形参
    static <T> void test(Collection<T> from, Collection<T> to) {
        for (T ele : from) {
            to.add(ele);
        }
    }

    public static void main(String[] args) {
        List<Object> as = new ArrayList<>();
        List<String> ao = new ArrayList<>();
        // 下面代码将产生编译错误 ，编译器无法正确识别T所代表的实际类型
        //test(as, ao);
    }

    /*
    * 该方法用于将前一个集合里的元素复制到下一个集合中，该方法中的两个形参from、to的类型都是Collection<T>，
    * 这要求调用该方法时的两个集合实参中的泛型类型相同，否则编译器无法准确地推断出泛型方法中泛型形参的类型

    * */
}

 class RightTest {
    // 声明一个泛型方法，该泛型方法中带一个T形参
    static <T> void test(Collection<? extends T> from, Collection<T> to) {
        for (T ele : from) {
            to.add(ele);
        }
    }

    public static void main(String[] args) {
        List<Object> ao = new ArrayList<>();
        List<String> as = new ArrayList<>();
        // 下面代码完全正常
        test(as, ao);
    }

    /*该方法的前一个形参类型改为Collection<? extends T>，这种采用类型通配符的表示方式，
    只要test()方法的前一个Collection集合里的元素型是后一个Collection集合里元素类型的子类即可
    * */

     /* 到底何时使用泛型方法？何时使用类型通配符呢
     * */
}