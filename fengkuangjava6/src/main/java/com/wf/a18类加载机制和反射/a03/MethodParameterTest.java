package com.wf.a18类加载机制和反射.a03;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.List;

/*
 *  Parameter 方法参数类
 * */
class Test {
    public void replace(String str, List<String> list) {
    }
}

public class MethodParameterTest {
    public static void main(String[] args) throws Exception {
        // 获取String的类
        Class<Test> clazz = Test.class;
        // 获取String类的带两个参数的replace()方法
        Method replace = clazz.getMethod("replace", String.class, List.class);
        // 获取指定方法的参数个数
        System.out.println("replace方法参数个数：" + replace.getParameterCount());
        // 获取replace的所有参数信息
        Parameter[] parameters = replace.getParameters();
        int index = 1;
        // 遍历所有参数
        for (Parameter p : parameters) {
            if (p.isNamePresent()) { // 移除pom.xml中的plugin配置 <arg>-parameters</arg>
                System.out.println("---第" + index++ + "个参数信息---");
                System.out.println("参数名：" + p.getName());
                System.out.println("形参类型：" + p.getType());
                System.out.println("泛型类型：" + p.getParameterizedType());
            }else{
                System.out.println("else ---第" + index++ + "个参数信息---");
                System.out.println("else 参数名：" + p.getName());
                System.out.println("else 形参类型：" + p.getType());
                System.out.println("else 泛型类型：" + p.getParameterizedType());
            }
        }
    }
    /* 指定-parameters选项
    *
    * 1.  getModifiers()：获取修饰该形参的修饰符
    * 2.  String getName()：获取形参名
    * 3.  Type getParameterizedType()：获取带泛型的形参类型
    * 4.  Class<?> getType()：获取形参类型
    * 5. boolean isNamePresent()：该方法返回该类的class文件中是否包含了方法的形参名信息
    * 6. boolean isVarArgs()：该方法用于判断该参数是否为个数可变的形参
    *
    * */
}
