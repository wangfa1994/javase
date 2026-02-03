package com.wf.a06面向对象下.a67;

/*
静态内部类可以包含静态成员，也可以包含非静态成员。根据静
态成员不能访问非静态成员的规则，静态内部类不能访问外部类的实
例成员，只能访问外部类的类成员。即使是静态内部类的实例方法也
不能访问外部类的实例成员，只能访问外部类的静态成员
* */
public class StaticInnerClassTest {
    private int prop1 = 5;
    private static int prop2 = 9;
    static class StaticInnerClass
    {
        // 静态内部类里可以包含静态成员
        private static int age;
        private int agree;
        public void accessOuterProp()
        {
            // 下面代码出现错误：
            // 静态内部类无法访问外部类的实例变量
//			System.out.println(prop1);
            // 下面代码正常
            System.out.println(prop2);
        }
    }
}