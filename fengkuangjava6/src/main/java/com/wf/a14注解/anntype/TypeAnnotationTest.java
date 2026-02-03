package com.wf.a14注解.anntype;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.util.List;

// 定义一个简单的类型注解，不带任何成员变量
@Target(ElementType.TYPE_USE)
@interface NotNull{

}


// 定义类时使用类型注解
@NotNull
public class TypeAnnotationTest  implements @NotNull Serializable {
    // 方法形参中使用类型注解
    public static void main(@NotNull String[] args)
    // throws时使用类型注解
            throws @NotNull FileNotFoundException {
        Object obj = "fkjava.org";
        // 强制类型转换时使用类型注解
        String str = (@NotNull String)obj;
        // 创建对象时使用类型注解
        Object win = new @NotNull JFrame("疯狂软件");
    }
    // 泛型中使用类型注解
    public void foo(List<@NotNull String> info){

    }

    /*
    *  Java 8为ElementType枚举增加了TYPE_PARAMETER、TYPE_USE两个枚举值，
    * 这样就允许定义注解时使用@Target（ElementType.TYPE_USE）修饰，这种注解被称为类型注解（Type Annotation），类型注解可用于修饰在任何地方出现的类型。
    * 在Java 8以前，只能在定义各种程序元素（定义类、定义接口、定义方法、定义成员变量……）时使用注解。从Java 8开始，类型注解可以修饰在任何地方出现的类型。
    * 比如，允许在如下位置使用类型注解。
    * 创建对象（用new关键字创建）。类型转换。使用implements实现接口。使用throws声明抛出异常。
    * 上面这些情形都会用到类型，因此都可以使用类型注解来修饰
    *
    *
    *
    * */
}
