package com.wf;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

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
        //System.out.println(NestTest.class.getNestHost());
    }
    /*
    Java 11为Class类新增了如下方法。
    1. Class<?> getNestHost()：返回该类所属的嵌套属主。
    2. boolean isNestmateOf(Class<?> c)：判断该类是否为c的嵌套同伴（nestmate），只要两个类有相同的嵌套属主，它们就是嵌套同伴。
    3. Class<?>[] getNestMembers()：获取该类的所有嵌套成员
    * */

}
