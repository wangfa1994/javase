package com.wf.a15输入输出.a08.a05externalizable;

import java.io.IOException;

public class Person implements java.io.Externalizable {
    private String name;
    private int age;

    // 注意必须提供无参数的构造器，否则反序列化时会失败。
    public Person() {
        System.out.println("无参构造器必须提供");
    }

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

    /*
    * 需要序列化的类实现writeExternal()方法来保存对象的状态。
    * 该方法调用DataOutput（它是ObjectOutput的父接口）的方法来保存基本类型的实例变量值，
    * 调用ObjectOutput的writeObject()方法来保存引用类型的实例变量值
    * */
    public void writeExternal(java.io.ObjectOutput out) throws IOException {
        System.out.println("进入 writeExternal 方法");
        // 将name实例变量的值反转后写入二进制流
        out.writeObject(new StringBuffer(name).reverse());
        out.writeInt(age);
    }

    /* 需要序列化的类实现readExternal()方法来实现反序列化。
    该方法调用DataInput（它是ObjectInput的父接口）的方法来恢复基本类型的实例变量值，
    调用ObjectInput的readObject()方法来恢复引用类型的实例变量值
    *
    * */
    public void readExternal(java.io.ObjectInput in) throws IOException, ClassNotFoundException {
        System.out.println("进入 readExternal 方法");
        // 将读取的字符串反转后赋给name实例变量
        this.name = ((StringBuffer) in.readObject()).reverse().toString();
        this.age = in.readInt();
    }
}