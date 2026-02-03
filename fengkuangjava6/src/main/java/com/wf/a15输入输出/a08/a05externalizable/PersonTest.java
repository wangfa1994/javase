package com.wf.a15输入输出.a08.a05externalizable;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class PersonTest {

    public static void main(String[] args) {
        try (
                // 创建一个ObjectOutputStream输入流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/externalizablePerson.txt"));
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/externalizablePerson.txt"))
        ) {
            Person person = new Person("孙悟空",800);
            oos.writeObject(person);
            System.out.println("序列化结束，开始反序列化，反序列化必须存在无参构造器");
            Person person1 = (Person) ois.readObject();
            System.out.println(person1 == person);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    /*
    * 当使用Externalizable机制反序列化对象时，程序会先使用public的无参数构造器创建实例，
    * 然后才执行readExternal()方法进行反序列化，因此实现Externalizable的序列化类必须提供public的无参数构造器
    *
    *  Serialize 系统自动存储必要的信息， java内建支持，易于实现，性能略差
    *  Externalizable 程序员决定存储哪些信息，提供了两个空方法需要进行实现，性能略好
    *
    * */
}
