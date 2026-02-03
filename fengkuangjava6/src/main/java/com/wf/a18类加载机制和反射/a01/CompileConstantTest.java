package com.wf.a18类加载机制和反射.a01;

class MyTest
{
    static
    {
        System.out.println("静态初始化块...");
    }
    // 使用一个字符串直接量为static final的类变量赋值
    static final String compileConstant = "疯狂Java讲义";
    //static final String compileConstant = "疯狂Java讲义:"+System.currentTimeMillis(); // 编译期间不能确定会触发类的初始化
}

/*
*  在编译期间能确定的值，直接在编译期间确定，不会触发类的初始化流程
*
* 另外需要注意的是如果类变量使用了final修饰，并且它的值可以在编译时确定下来，那么其他类如果使用了该类变量。实际上不是使用该类变量，而是是直接使用了常量。
*
* */
public class CompileConstantTest
{
    public static void main(String[] args)
    {
        // 访问、输出MyTest中的compileConstant类变量
        System.out.println(MyTest.compileConstant);
    }
}