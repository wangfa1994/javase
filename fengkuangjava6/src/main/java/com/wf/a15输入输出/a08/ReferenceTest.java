package com.wf.a15输入输出.a08;

import java.io.*;

/*
* 1. 引用对象必须是可序列化的，否则的话，也会导致引用对象的类也无法序列化.
*Teacher类持有一个PersonNoSerializable类的引用，只有PersonNoSerializable类是可序列化的，Teacher类才是可序列化的。
* 如果PersonNoSerializable类不可序列化，则无论Teacher类是否实现Serializable、Externalizable接口，则Teacher类都是不可序列化的。
*
* */
public class ReferenceTest {

    public static void main(String[] args) {
        writeObject();
        System.out.println("写入完成，开始反序列化");
        readObject();
    }

    public static void writeObject() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/teacherNoSerObject.txt"))
        ) {
            PersonNoSerializable personNoSerializable = new PersonNoSerializable("孙悟空学生",18);
            var per = new TeacherNoSer("孙悟空",personNoSerializable);
            // 第二步：将per对象写入输出流
            //
            //
            oos.writeObject(per);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    public static void readObject() {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/teacherNoSerObject.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            TeacherNoSer p = (TeacherNoSer) ois.readObject();
            System.out.println("名字为：" + p.getName() + "\t 学生为：" + p.getStudent());
            System.out.println("反序列化没有通过构造器进行构造对象,反序列化时，并没有输出“有参数的构造器”，这说明构造器没有被调用");
        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }
}
