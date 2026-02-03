package com.wf.a06面向对象下.a67;

public class InnerNoStatic {
    private String string;
    private class InnerClass
    {
        /*
        下面三个静态声明都将引发如下编译错误:
        非静态内部类不能有静态声明
        */
        static
        {
            System.out.println("==========");
        }
        private static int inProp;
        private static void test(){}
        static int staticField = 10;

        static void staticMethod() {
            System.out.println("hello");
        }
    }
}
