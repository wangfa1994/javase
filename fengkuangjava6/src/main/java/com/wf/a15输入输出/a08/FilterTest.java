package com.wf.a15输入输出.a08;


import java.io.*;

/*
 * JAVA 9 新功能，添加反序列化的过滤器
 *   ois.setObjectInputFilter(ObjectInputFilter)
 *   ois.getObjectInputFilter()
 *
 *
 * */
public class FilterTest {

    public static void main(String[] args) {
        try (
                // 创建一个ObjectInputStream输入流
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./fengkuangjava6/objectFilter.txt"))
        ) {
            ois.setObjectInputFilter((info) -> {
                System.out.println("===执行数据过滤===");
                ObjectInputFilter serialFilter = ObjectInputFilter.Config.getSerialFilter();
                if (serialFilter != null) {
                    // 首先使用ObjectInputFilter执行默认的检查
                    ObjectInputFilter.Status status = serialFilter.checkInput(info);
                    // 如果默认检查的结果不是Status.UNDECIDED
                    if (status != ObjectInputFilter.Status.UNDECIDED) {
                        // 直接返回检查结果
                        return status;
                    }
                }
                // 如果要恢复的对象不是1个
                if (info.references() != 1) { // 修改为==1 会进行报错，拒绝恢复
                    // 不允许恢复对象
                    return ObjectInputFilter.Status.REJECTED;
                }
                if (info.serialClass() != null &&
                    // 如果恢复的不是Person类
                    info.serialClass() != Person.class) {
                    // 不允许恢复对象
                    return ObjectInputFilter.Status.REJECTED;
                }
                return ObjectInputFilter.Status.UNDECIDED;
            });
            // 从输入流中读取一个Java对象，并将其强制类型转换为Person类
            Person p = (Person) ois.readObject();
            System.out.println("名字为：" + p.getName()
                               + "\n年龄为：" + p.getAge());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /*
    *  重写checkInput()方法时先使用默认的ObjectInputFilter执行检查，如果检查结果不是Status.UNDECIDED，程序直接返回检查结果。
    * 接下来程序通过FilterInfo检验序列化数据，如果序列化数据中的对象不唯一（数据已被污染），程序拒绝执行反序列化；如果序列化数据中的
    * 对象不是Person对象（数据被污染），程序拒绝执行反序列化。通过这种检查，程序可以保证反序列化出来的是唯一的Person对象，这样就让反序列化更加安全、健壮
    * */


    static {
        try (
                // 第一步：创建一个ObjectOutputStream输出流
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("./fengkuangjava6/objectFilter.txt"))
        ) {
            var per = new Person("孙悟空", 500);
            // 第二步：将per对象写入输出流
            oos.writeObject(per);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
