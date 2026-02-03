package com.wf.a15输入输出.a08;

public class PersonNoSerializable {
    private String name;
    private int age;

    public PersonNoSerializable() {
        System.out.println("无参数的构造器");
    }

    // 注意此处没有提供无参数的构造器!
    public PersonNoSerializable(String name, int age) {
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
}
