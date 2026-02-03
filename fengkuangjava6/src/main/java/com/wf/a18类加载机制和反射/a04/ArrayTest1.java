package com.wf.a18类加载机制和反射.a04;

import java.lang.reflect.Array;

/*
*  Array操作类 用于操作数组
*
* */
public class ArrayTest1 {
    public static void main(String args[]) {
        try {
            // 创建一个元素类型为String ，长度为10的数组
            Object arr = Array.newInstance(String.class, 5);
            // 依次为arr数组中index为2、63的元素赋值
            Array.set(arr, 2, "疯狂Java讲义");
            Array.set(arr, 3, "轻量级Java EE企业应用实战");
            // 依次取出arr数组中index为5、6的元素的值
            Object book1 = Array.get(arr, 2);
            Object book2 = Array.get(arr, 3);
            // 输出arr数组中index为5、6的元素
            System.out.println(book1);
            System.out.println(book2);
            System.out.println(arr);
        } catch (Throwable e) {
            System.err.println(e);
        }
    }

    /*
    * 1. static Object newInstance(Class<?> componentType, int... dimensions) 创建一个具有指定的元素类型、指定维度的新数组
    * 2. static xxx getXxx(Object array, int index)：返回array数组中第index个元素，xxx是各种基本数据类型，如果数组元素是引用类型，则该方法变为get(Object array ， int index)
    * 3. static void setXxx(Object array, int index, xxx val)：将array数组中第index个元素的值设为val,xxx是各种基本数据类型，如果数组元素是引用类型，则该方法变为set(Object array ， int index)
    *
    * Array的newInstance()方法签名返回的是Object ，这个方法签名中使用了Class<?>泛型，但并没有真正利用这个泛型，使用泛型的话是不是就不需要进行强制转换了呢？
    * static <T> T[] newInstance(Class<T> componentType, int... dimensions)
    * */
}
