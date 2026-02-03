package com.wf.a15输入输出.a08.a02customerSer;


import java.io.*;

// 自定义序列化机制 ，要进行序列化的对象实现对象的方法即可
public class WriteReadPersonTest {

    public static void main(String[] args) {
        writeObject();
        System.out.println("写入完成，开始反序列化");
        readObject();
    }
    public static void writeObject() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/personCustomer.txt"))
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
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/personCustomer.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            Person p = (Person) ois.readObject();
            System.out.println("名字为：" + p.getName() + "\t 年龄为：" + p.getAge());
        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }


}
