package com.wf.a18类加载机制和反射.a01;

class Tester {
    static {
        System.out.println("Tester类的静态初始化块...");
    }
}

/*
 *  调用 ClassLoader.loadClass不会触发类的初始化，这个只会进行三个步骤中的一个
 * 不同的类加载器
 * */
public class ClassLoaderTest {
    public static void main(String[] args)
            throws ClassNotFoundException {
        ClassLoader cl = ClassLoader.getSystemClassLoader();
        // 下面语句仅仅是加载Tester类
        cl.loadClass("com.wf.a18类加载机制和反射.a01.Tester");

        System.out.println("系统加载Tester类");
        // 下面语句才会初始化Tester类
        Class.forName("com.wf.a18类加载机制和反射.a01.Tester");
    }
}