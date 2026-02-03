package com.wf.a15输入输出.a08.parentChildren;

import java.io.*;

public class Main {

    public static void main(String[] args) {

       /* writeObject();
        System.out.println("序列化完成，开始反序列化");
        readObject();*/

        writeObjectSer();
        System.out.println("序列化完成，开始反序列化");
        readObjectSer();
    }


    // 如果父类是不可序列化的，必须存在带有无参数的构造器，则该父类中定义的成员变量值不会序列化到二进制流中,
    // 如果没有无参构造器，则在反序列的时候报错 InvalidClassException
    public static void writeObject() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/children.txt"))
        ) {
            // 第二步：将per对象写入输出流
            Children children = new Children("childrenName","personName");
            oos.writeObject(children);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    public static void readObject() {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/children.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            Children p = (Children) ois.readObject();
            System.out.println("父类名字为：" + p.getPersonName() + "\t 子类名字为：" + p.getChildrenName());
        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }


    // 父类也是可序列化的

    public static void writeObjectSer() {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/childrenSer.txt"))
        ) {
            // 第二步：将per对象写入输出流
            ChildrenPersonSer children = new ChildrenPersonSer("childrenName","personName");
            oos.writeObject(children);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    public static void readObjectSer() {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/childrenSer.txt"))
        ) {
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类 完成反序列过程
            ChildrenPersonSer p = (ChildrenPersonSer) ois.readObject();
            System.out.println("父类名字为：" + p.getPersonName() + "\t 子类名字为：" + p.getChildrenName());
        } catch (ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
        }
    }
}
