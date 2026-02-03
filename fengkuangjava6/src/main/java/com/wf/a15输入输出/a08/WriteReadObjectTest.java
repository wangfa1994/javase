package com.wf.a15输入输出.a08;

import java.io.*;

// 使用ObjectOutputStream 进行对象的序列化
// 使用ObjectInputStream 进行对象的反序列化
public class WriteReadObjectTest {

    public static void main(String[] args) {
        writeObject();
        System.out.println("写入完成，开始反序列化");
        readObject();
    }
    public static void writeObject() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/object.txt"))
        ) {
            var per = new Person("孙悟空", 500);
            // 第二步：将per对象写入输出流
            oos.writeObject(per);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    public static void readObject() {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/object.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            Person p = (Person) ois.readObject();
            System.out.println("名字为：" + p.getName() + "\t 年龄为：" + p.getAge());
            System.out.println("反序列化没有通过构造器进行构造对象,反序列化时，并没有输出“有参数的构造器”，这说明构造器没有被调用");
        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }

    /*
    * 必须指出的是，反序列化读取的仅仅是Java对象的数据，而不是Java类，因此采用反序列化恢复Java对象时，必须提供该Java对象所属类的class文件，否则将会引发ClassNotFoundException异常
    * 反序列化机制无须通过构造器来初始化Java对象，
    * 对于非序列化类的对象，反序列化过程中会抛出NotSerializableException
    * ObjectInputStream.readObject方法会抛出ClassNotFoundException异常
    * */
}
