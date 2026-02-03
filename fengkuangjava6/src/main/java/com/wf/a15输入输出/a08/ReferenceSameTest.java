package com.wf.a15输入输出.a08;

import java.io.*;
/*
*  当序列化时，多个对象组合的对象是同一个的话，则反序列出来的时候，也是相同的
*  Java序列化机制采用了一种特殊的序列化算法来保证这种机制：
*  1.所有保存到磁盘中的对象都有一个序列化编号
*  2. 程序试图序列化一个对象时，程序将先检查该对象是否已经被序列化过，只有该对象从未（在本次虚拟机中）被序列化过，系统才会将该对象转换成字节序列并输出
*  3. 如果某个对象已经序列化过，程序将只是直接输出一个序列化编号，而不是再次重新序列化该对象
* 通过该机制不难看出，当多次调用writeObject()方法输出同一个对象时，只有第一次调用writeObject()方法时才会将该对象转换成字节序列并输出
*
* */
public class ReferenceSameTest {
    public static void main(String[] args) {
        writeObject();
        System.out.println("写入完成，开始反序列化");
        readObject();
    }

    public static void writeObject() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/teacherSame.txt"))
        ) {
            Person person = new Person("孙悟空学生",18);
            var per = new TeacherSer("孙悟空",person);
            // 第二步：将per对象写入输出流
            oos.writeObject(per);

            // 第三步，再写入一个对象
            var per2= new TeacherSer("猪八戒",person);
            oos.writeObject(per2);

            // 一共写入两个对象，加上引用的，一共是三个对象
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    public static void readObject() {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/teacherSame.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            TeacherSer p = (TeacherSer) ois.readObject();
            System.out.println("取出第一个对象：名字为：" + p.getName() + "\t 学生为：" + p.getStudent());

            TeacherSer p1 = (TeacherSer) ois.readObject();
            System.out.println("取出第二个对象：名字为：" + p1.getName() + "\t 学生为：" + p1.getStudent());

        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }

}
