package com.wf.a06面向对象下.a67;

/*
*静态成员不能访问非静态成员的规则，外部类的静态方法、静态代码块不能访问非静态内部类，包括不能使用非静态内部类定义
变量、创建实例等。总之，不允许在外部类的静态成员中直接使用非静态内部类
*
*
* */
public class StaticTest {
    // 定义一个非静态的内部类，是一个空类
    private class In{}
    // 外部类的静态方法
    public static void main(String[] args)
    {
        // 下面代码引发编译异常，因为静态成员（main()方法）
        // 无法访问非静态成员（In类）
       //  new In();
    }
}