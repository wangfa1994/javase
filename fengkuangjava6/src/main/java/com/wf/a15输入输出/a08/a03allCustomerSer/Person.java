package com.wf.a15输入输出.a08.a03allCustomerSer;

import java.io.ObjectStreamException;
import java.io.Serial;
import java.util.ArrayList;

public class Person implements java.io.Serializable {
    private String name;
    private int age;

    // 注意此处没有提供无参数的构造器!
    public Person(String name, int age) {
        System.out.println("有参数的构造器");
        this.name = name;
        this.age = age;
    }
    // 省略name与age的setter和getter方法

    // name的setter和getter方法
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    // age的setter和getter方法
    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }


    //	重写writeReplace方法，程序在序列化该对象之前，先调用该方法，如果进行反list，则无法触发readResolve，因为你在反序列化为List ，list没有这个方法
    private Object writeReplace() throws ObjectStreamException {
        System.out.println("进入 writeReplace 方法");
        ArrayList<Object> list = new ArrayList<>();
        list.add(name);
        list.add(age);
        return list;
    }

    // 无法触发，下面的一对可以触发
    @Serial
    private Object readResolve() throws ObjectStreamException {
        System.out.println("进入 readResolve 方法");
        ArrayList<Object> list = new ArrayList<>();
        list.add(name);
        list.add(age);
        return list;
    }


    // ===================================================================

    //	重写writeReplace方法，程序在序列化该对象之前，先调用该方法 ，修饰符可以任意
   /* @Serial
    private Object writeReplace() throws ObjectStreamException {
        System.out.println("进入 writeReplace 方法");
        this.age=700;
        this.name="writeReplace";
        return this;
    }

    @Serial
    private Object readResolve() throws ObjectStreamException{
        System.out.println("进入 readResolve 方法");
        this.age=700+200;
        this.name="readResolve";
        return this;
    }*/
// ===================================================================


    @Override
    public String toString() {
        return "Person{" +
               "name='" + name + '\'' +
               ", age=" + age +
               '}';
    }
}
