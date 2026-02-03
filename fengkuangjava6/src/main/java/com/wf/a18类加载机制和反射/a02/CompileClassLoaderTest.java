package com.wf.a18类加载机制和反射.a02;

import java.lang.reflect.Method;

public class CompileClassLoaderTest {


    // 定义一个主方法
    public static void main(String[] args) throws Exception {
        // 如果运行该程序时没有参数，即没有目标类



        // 第一个参数是需要运行的类
        String progClass = "com.wf.a18类加载机制和反射.a02.CompileClassLoaderTest";
        CompileClassLoader ccl = new CompileClassLoader();
        // 加载需要运行的类
        Class<?> clazz = ccl.loadClass(progClass);
        // 获取需要运行的类的主方法
        Method main = clazz.getMethod("sayHello",String.class);

        Object invoke = main.invoke(null, "hello");
        System.out.println("结果为："+invoke);
    }


    public static String sayHello(String param){
        System.out.println("say: "+param);
        return param;
    }
}
