package com.wf.a18类加载机制和反射.a04;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/*java 11 新增针对嵌套类的处理

在Java 11之前，外部类可以访问内部类的private成员，内部类之间也可相互访问对方的private成员；但如果外部类通过反射访问内部类的private成员，或者内部类之间通过反射访问对方的private成员，
这就不行了 ,会进行报错IllegalAccessException

* */
public class NestTest {
    public class InA{
        // 内部类A 两个private成员
        private int age = 2;
        private void foo(){
            System.out.println("InA private 的foo 方法");
        }
    }
    public class InB{
        // 内部类的两个private 成员
        private String name="fengkuang java";
        private void bar() throws Exception{
            InA a = new InA();
            // 访问另外一个类的内部类完全没有问题
            a.age=20;
            System.out.println(a.age);
            a.foo();
            System.out.println("InB private 的 bar 方法");

            // 通过反射访问另外一个内部类的private成员 java 11之前报错 java 11 之后可以
            Field f = InA.class.getDeclaredField("age");
            f.set(a,29);
            System.out.println(f.get(a));
            Method m = InA.class.getDeclaredMethod("foo");
            m.invoke(a);
        }
    }

    public void info() throws Exception{
        InB b = new InB();
        // 外部类访问内部类的private变量，没问题
        b.name="crazyit.org";
        System.out.println(b.name);
        b.bar();
        // 外部类通过反射访问内部类的private成员 java 11之前报错 java 11 之后可以
        Field f = InB.class.getDeclaredField("name");
        f.set(b,"kfjava.org");
        System.out.println(f.get(b));
        Method m = InB.class.getDeclaredMethod("bar");
        m.invoke(b);
    }

    public static void main(String[] args) throws Exception {
        new NestTest().info();
        // 获取NestTest的嵌套主类，返回自身，他是最外部类
        System.out.println(NestTest.class.getNestHost());
        // 获取NestTest$InA的嵌套主类，返回NestTest
        System.out.println(Class.forName("com.wf.a18类加载机制和反射.a04.NestTest$InA").getNestHost());
        //获取所有的嵌套成员 返回 NestTest NestTest$InA NestTest$InB 三个
        System.out.println(Arrays.toString(NestTest.class.getNestMembers()));
        // 判断NestTest$InA 和 NestTest$InB 是否为嵌套同伴 返回true
        System.out.println(Class.forName("com.wf.a18类加载机制和反射.a04.NestTest$InA").isNestmateOf(Class.forName("com.wf.a18类加载机制和反射.a04.NestTest$InB")));
    }

}
