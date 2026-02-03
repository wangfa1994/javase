package com.wf.a06面向对象下.a68;


/*
* Lambda表达式的代码块只有一条代码，还可以在代码块中使用方法引
用和构造器引用。
* */

import javax.swing.*;

@FunctionalInterface
interface Converter{
    Integer convert(String from);
}
@FunctionalInterface
interface MyTest
{
    String test(String a , int b , int c);
}
@FunctionalInterface
interface YourTest
{
    JFrame win(String title);
}
public class MethodRefer
{
    public static void main(String[] args)
    {
        System.out.println("引用类方法================================");
        // 下面代码使用Lambda表达式创建Converter对象， 只有一条语句，省略花括号，而且会将这个代码的值作为返回值
		Converter converter1 = from -> Integer.valueOf(from);


		//方法引用代替Lambda表达式：引用类方法。 函数式接口中被实现方法的全部参数传给该类方法作为参数。
//		Converter converter1 = Integer::valueOf;

//		Integer val = converter1.convert("99"); // 当调用Converter接口中的唯一的抽象方法时，调用参数将会传给Integer类的valueOf()类方法
//		System.out.println(val); // 输出整数99


        System.out.println("引用特定对象的实例方法================================");
        // 下面代码使用Lambda表达式创建Converter对象 只有一条语句，省略花括号，而且会将这个代码的值作为返回值
		Converter converter2 = from -> "fkit.org".indexOf(from);

        Integer value = converter2.convert("it");
		System.out.println(value); // 输出2

		// 方法引用代替Lambda表达式：引用特定对象的实例方法。
		// 函数式接口中被实现方法的全部参数传给该方法作为参数。
//		Converter converter2 = "fkit.org"::indexOf;


        System.out.println("引用某类对象的实例方法================================");
        // 下面代码使用Lambda表达式创建MyTest对象
//		MyTest mt = (a , b , c) -> a.substring(b , c);
        // 方法引用代替Lambda表达式：引用某类对象的实例方法。
        // 函数式接口中被实现方法的第一个参数作为调用者，
        // 后面的参数全部传给该方法作为参数。
//		MyTest mt = String::substring;
//		String str = mt.test("Java I Love you" , 2 , 9);
//		System.out.println(str); // 输出:va I Lo


        System.out.println("引用构造器================================");
        // 下面代码使用Lambda表达式创建YourTest对象
//		YourTest yt = (String a) -> new JFrame(a);
        // 构造器引用代替Lambda表达式。
        // 函数式接口中被实现方法的全部参数传给该构造器作为参数。
        YourTest yt = JFrame::new;
        JFrame jf = yt.win("我的窗口");
        System.out.println(jf);
    }
}
