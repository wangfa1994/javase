package com.wf.a09泛型.a91;



interface Foo<T> {
    void test(T t);
}

// 在匿名内部类中使用菱形语法
public class AnnoymousDiamond {
    public static void main(String[] args) {

        // 指定Foo类中泛型为String
        Foo<String> f = new Foo<>() {
            // test()方法的参数类型为String
            public void test(String t) {
                System.out.println("test方法的t参数为：" + t);
            }
        };

        // 使用泛型通配符，此时相当于通配符的上限为Object
        Foo<?> fo = new Foo<>() {
            // test()方法的参数类型为Object
            public void test(Object t) {
                System.out.println("test方法的Object参数为：" + t);
            }
        };

        // 使用泛型通配符，通配符的上限为Number
        Foo<? extends Number> fn = new Foo<>() {
            // 此时test()方法的参数类型为Number
            public void test(Number t) {
                System.out.println("test方法的Number参数为：" + t);
            }
        };
    }
    // Java 9再次增强了“菱形”语法，它甚至允许在创建匿名内部类
    //时使用菱形语法，Java可根据上下文来推断匿名内部类中泛型的类
    //型。
}