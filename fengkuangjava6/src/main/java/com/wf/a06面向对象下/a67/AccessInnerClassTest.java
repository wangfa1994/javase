package com.wf.a06面向对象下.a67;


/*
* 外部类依然不能直接访问静态内部类的成员，但可以使用静态内
部类的类名作为调用者来访问静态内部类的类成员，也可以使用静态
内部类对象作为调用者来访问静态内部类的实例成员
* */
public class AccessInnerClassTest {
    static class StaticInnerClass {
        private static int prop1 = 5;
        private int prop2 = 9;
    }

    public void accessInnerProp() {
        // System.out.println(prop1);
        // 上面代码出现错误，应改为如下形式：
        // 通过类名访问静态内部类的类成员
        System.out.println(StaticInnerClass.prop1);
        // System.out.println(prop2);
        // 上面代码出现错误，应改为如下形式：
        // 通过实例访问静态内部类的实例成员
        System.out.println(new StaticInnerClass().prop2);
    }
}

