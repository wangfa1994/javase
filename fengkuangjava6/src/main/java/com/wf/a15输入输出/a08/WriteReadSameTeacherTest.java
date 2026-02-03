package com.wf.a15输入输出.a08;

import java.io.*;

/*
* 如果两个Teacher对象引用了同一个Person对象，会产生几个对象?
答：会产生三个对象，两个Teacher，和一个Person对象，引用的同一个Person对象，在反序列化的时候得到的仍然是一个相同的对象。java通过一种机制进行了保证：
1. 所有保存到磁盘中的对象都有一个序列化编号。
2. 当程序试图序列化一个对象时，程序将先检查该对象是否已经被序列化过，只有该对象从未（在本次虚拟机中）被序列化过，系统才会将该对象转换成字节序列并输出
3. 如果某个对象已经序列化过，程序将只是直接输出一个序列化编号，而不是再次重新序列化该对象。
当多次调用writeObject()方法输出同一个对象时，只有第一次调用writeObject()方法时才会将该对象转换成字节序列并输出。
*
* */
public class WriteReadSameTeacherTest {

    public static void main(String[] args) {
       // writeTeacher();
        System.out.println("序列化完成，开始反序列化");
        readTeacher();
    }

    public static void writeTeacher() {
        try (
                // 创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/teacherMore.txt"))
        ) {
            Person per = new Person("孙悟空", 500);
            Teacher t1 = new Teacher("唐僧", per);
            Teacher t2 = new Teacher("菩提祖师", per);
            // 依次将四个对象写入输出流 ,写入了两个t2
            oos.writeObject(t1);
            oos.writeObject(t2);
            oos.writeObject(per);
            oos.writeObject(t2);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void readTeacher() {
        try (
                // 创建一个ObjectInputStream输出流
                ObjectInputStream ois = new ObjectInputStream(
                        new FileInputStream("./fengkuangjava6/teacherMore.txt"))
        ) {
            // 依次读取ObjectInputStream输入流中的四个对象
            Teacher t1 = (Teacher) ois.readObject();
            Teacher t2 = (Teacher) ois.readObject();
            Person p = (Person) ois.readObject();
            Teacher t3 = (Teacher) ois.readObject();
            // 输出true
            System.out.println("t1的student引用和p是否相同：" + (t1.getStudent() == p));
            // 输出true
            System.out.println("t2的student引用和p是否相同：" + (t2.getStudent() == p));
            // 输出true
            System.out.println("t2和t3是否是同一个对象：" + (t2 == t3));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }


}
