package com.wf.a06面向对象下.a67;

import java.util.function.Consumer;

/*
静态内部类是外部类的一个静态成员，因此外部类的所有方法、所有初始化块中可以使用静态内部类来定义变量、创建对象等
*/
public class StaticInnerUseDemo {

    private String name;

    private InnerStaticClass innerStaticClass;


    {
        String age = new InnerStaticClass().age; // 使用静态内部类定义变量

        innerStaticClass = new InnerStaticClass();
    }


    public void sayAge(){
        InnerStaticClass innerStaticClass;
    }


    static class InnerStaticClass{

        private String age;

    }

    public static void test(Consumer<Integer> consumer){
        Integer i = 10;
        consumer.accept(i);
    }

    public static void main(String[] args) {
        Consumer<Integer> consumer =    new Consumer<>(){
            @Override
            public void accept(Integer s) {
                System.out.println(s);
            }
        };


        StaticInnerUseDemo.test(consumer);

    }


}
