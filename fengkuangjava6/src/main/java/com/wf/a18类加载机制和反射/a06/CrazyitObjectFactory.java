package com.wf.a18类加载机制和反射.a06;

import javax.swing.*;
import java.lang.reflect.Array;
import java.util.Date;

/**
 * 从JDK 5以后，Java的Class类增加了泛型功能，从而允许使用泛型
 * 来限制Class类，例如，String.class的类型实际上是Class<String>。
 * 如果Class对应的类暂时未知，则使用Class<?>。通过在反射中使用泛
 * 型，可以避免使用反射生成的对象需要强制类型转换
 */
public class CrazyitObjectFactory {

    public static Object getInstance(String clsName) {
        try {
            // 创建指定类对应的Class对象
            Class<?> cls = Class.forName(clsName);
            cls.getField("").getType();
            // 返回使用该Class对象所创建的实例
            return cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 使用Class<T>泛型可以避免强制类型转换
    public static <T> T getInstance(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {

        // 不使用泛型的时候需要强制转换类型
        Date date = (Date) CrazyitObjectFactory.getInstance("java.util.Date");
        JFrame frame = (JFrame) CrazyitObjectFactory.getInstance("javax.swing.JFrame");

        System.out.println(date);
        System.out.println(frame);

        // 获取实例后无须类型转换
        Date d = CrazyitObjectFactory.getInstance(Date.class);
        JFrame f = CrazyitObjectFactory.getInstance(JFrame.class);

        System.out.println(d);
        System.out.println(f);

        System.out.println("================================================");
        arrayNewInstance();
    }


    // 对Array的newInstance方法进行包装 使用泛型
    @SuppressWarnings("unchecked")
    public static <T> T[] newInstance(Class<T> componentType, int length) {
        return (T[]) Array.newInstance(componentType, length);  //返回的Object进行强制转换
    }

    public static void arrayNewInstance() {
        // 使用CrazyitArray的newInstance()创建一维数组
        String[] arr = newInstance(String.class, 10);
        // 使用CrazyitArray的newInstance()创建二维数组
        // 在这种情况下，只要设置数组元素的类型是int[]即可。
        int[][] intArr = newInstance(int[].class, 5);
        arr[5] = "疯狂Java讲义";
        // intArr是二维数组，初始化该数组的第二个数组元素
        // 二维数组的元素必须是一维数组
        intArr[1] = new int[]{23, 12};
        System.out.println(arr[5]);
        System.out.println(intArr[1][1]);
    }
}
