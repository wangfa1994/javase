package com.wf.a09泛型.a93;

import java.util.ArrayList;
import java.util.List;

/* 演变中的 类型通配符 */
public class TypeGenerDemo {

    /* 出现编译提示泛型警告*/
    public static void test(List c){
        for (int i = 0; i < c.size(); i++) {
            System.out.println(c.get(i));
        }
    }

    /* 执行泛型的类型参数 */
    public static void test1(List<Object> c){
        for (int i = 0; i < c.size(); i++) {
            System.out.println(c.get(i));
        }
    }


    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
       // test1(integerList); // 使用Object 不能识别出对应的泛型参数， 表明List<String>对象不能被当成List<Object>对象使用，也就是说，List<String>类并不是List<Object>类的子类

        // 使用通配符解决问题 ,都可以进行处理
        test2(integerList);
        List<String> stringList = new ArrayList<>();
        test2(stringList);
    }

    /* 使用通配符 ，带通配符的List仅表示它是各种泛型List的父类
    * */
    public static void test2(List<?> c){
        for (int i = 0; i < c.size(); i++) {
            System.out.println(c.get(i));
        }

        // 这种使用是错误的，带通配符的List仅表示它是各种泛型List的父类，并不能把元素加入到其中 ，因为无法确定c集合中元素的类型，
        List<?> content = new ArrayList<String>();
        //content.add("1");
    }
}
