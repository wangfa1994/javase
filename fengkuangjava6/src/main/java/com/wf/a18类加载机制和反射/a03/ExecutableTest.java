package com.wf.a18类加载机制和反射.a03;

import java.lang.reflect.Executable;

/*
*  Executable 抽象基类的使用
*  Constructor 和 Method 是他的子类
* */
public class ExecutableTest {

    public static void main(String[] args) {

        Executable executable = null;
    }
    /*
    *  Executable基类提供了大量方法来获取修饰该方法或构造器的注解信息；
    * 还提供了isVarArgs()方法用于判断该方法或构造器是否包含数量可变的形参，
    * 以及通过getModifiers()方法来获取该方法或构造器的修饰符。除此之外，
    * Executable提供了如下两个方法来获取该方法或参数的形参个数及形参名。
    * 1. int getParameterCount()：获取该构造器或方法的形参个数。
    * 2. Parameter[] getParameters()：获取该构造器或方法的所有形参
    *
    * */
}
