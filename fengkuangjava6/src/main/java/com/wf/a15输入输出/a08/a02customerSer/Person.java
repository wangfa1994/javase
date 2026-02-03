package com.wf.a15输入输出.a08.a02customerSer;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serial;


/**
*  Person类提供了writeObject()和readObject()两个方法，
 *  其中writeObject()方法在保存Person对象时将其name实例变量包装成StringBuffer，并将其字符序列反转后写入；
 *  在readObject()方法中处理name的策略与此对应——先将读取的数据强制类型转换成StringBuffer，再将其反转后赋给name实例变量
*
*
* */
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


    /*
    * writeObject()方法负责写入特定类的实例状态，以便相应的readObject()方法可以恢复它。
    * 通过重写该方法，程序员可以完全获得对序列化机制的控制，可以自主决定哪些实例变量需要序列化，
    * 需要怎样序列化。在默认情况下，该方法会调用out.defaultWriteObject来保存Java对象的各实例变量，
    * 从而可以实现序列化Java对象状态的目的
    * */
    @Serial   // jdk 14 新增的注解
    private void writeObject(java.io.ObjectOutputStream out) throws IOException {
        System.out.println("进入 writeObject 方法");
        // 将name实例变量的值反转后写入二进制流
        out.writeObject(new StringBuffer(name).reverse());
        out.writeInt(age);
    }

    /*
     * readObject()方法负责从流中读取并恢复对象实例变量，通过重写该方法，程序员可以完全获得对反序列化机制的控制，可以自主决
     * 定需要反序列化哪些实例变量，以及如何进行反序列化。在默认情况下，该方法会调用in.defaultReadObject来恢复Java对象的非瞬态实
     * 例变量。在通常情况下，readObject()方法与writeObject()方法对应，如果writeObject()方法中对Java对象的实例变量进行了一些处
     * 理，则应该在readObject()方法中对其实例变量进行相应的反处理，以便正确恢复该对象
    * */
    @Serial
    private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
        System.out.println("进入 readObject 方法");

        // 将读取的字符串反转后赋给name实例变量
        this.name = ((StringBuffer) in.readObject()).reverse().toString();
        this.age = in.readInt();
    }
    /** writeObject()方法存储实例变量的顺序应该和readObject()方法中恢复实例变量的顺序一致，否则将不能正常恢复该Java对象

     * */


    /*
     *  当序列化流不完整时，readObjectNoData()方法可以用来正确地初始化反序列化的对象。
     * 在正常情况下，我们很少需要重写这个方法。但是，在需要确保序列化兼容性的高级场景中，它可能有用。通常，它用于处理不兼容的序列化版本变化
     *  例如，接收方使用的反序列化类的版本不同于发送方，或者接收方版本扩展的类不是发送方版本扩展的类，
     *  或者序列化流被篡改时，系统都会调用readObjectNoData()方法来初始化反序列化的对象
     */

    private void readObjectNoData() throws ObjectStreamException{
        System.out.println("错误啦，走到了这里");
        this.name="默认值name";this.age=0;
    }







}