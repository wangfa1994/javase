package com.wf.a07基础类库.a02;

import java.io.FileOutputStream;
import java.util.Map;
import java.util.Properties;

// System 用于获取系统相关信息
public class SystemTest {

    public static void main(String[] args) throws Exception {
        // 获取系统所有的环境变量
        Map<String, String> env = System.getenv();
        for (String name : env.keySet()) {
            System.out.println(name + " ---> " + env.get(name));
        }
        System.out.println("环境变量获取结束......");

        // 获取指定环境变量的值
        System.out.println(System.getenv("JAVA_HOME"));
        // 获取所有的系统属性
        Properties props = System.getProperties();
        // 将所有系统属性保存到props.txt文件中
        props.store(new FileOutputStream("./fengkuangjava6/props.txt")
                , "System Properties");
        // 输出特定的系统属性
        System.out.println(System.getProperty("os.name"));

        System.out.println("=============");
        Object o = new Object();
        System.out.println(System.identityHashCode(o));  // 它无视对象是否重写了 hashCode() 方法，总是返回默认的、基于对象原始内存地址的哈希值
        System.out.println(o.hashCode());
        System.out.println(System.lineSeparator());
        System.out.println(System.nanoTime());
        System.out.println(System.currentTimeMillis());
        System.gc();
        System.load("");
        System.loadLibrary("");
    }

    /* System类代表当前Java程序的运行平台，程序不能创建System类的对象，System类提供了一些类变量和类方法，允许直接通过System类来调用这些类变量和类方法
    *
    * System类提供了代表标准输入、标准输出和错误输出的类变量，并提供了一些静态方法用于访问环境变量、系统属性的方法，还提供了加载文件和动态链接库的方法
    *
    * System类还有两个获取系统当前时间的方法：currentTimeMillis()和nanoTime()，它们都返回一个long型整数。实际上它们都返回当前时间与UTC 1970年1月1日午夜的时间差，前者以
    * 毫秒作为单位，后者以纳秒作为单位。必须指出的是，这两个方法返回的时间粒度取决于底层操作系统，可能所在的操作系统根本不支持以毫秒、纳秒作为计时单位。
    * 例如，许多操作系统以几十毫秒为单位测量时间，currentTimeMillis()方法不可能返回精确的毫秒数；而nanoTime()方法很少用，因为大部分操作系统都不支持使用纳秒作为计时单位
    *
    *
    * System类还提供了一个identityHashCode(Object x)方法，该方法返回指定对象的精确hashCode值，也就是根据该对象的地址计算得到的hashCode值。
    * 当某个类的hashCode()方法被重写后，该类实例的hashCode()方法就不能唯一地标识该对象；但通过identityHashCode()方法返回的hashCode值，依然是根据该对象的地
    * 址计算得到的hashCode值。所以，如果两个对象的identityHashCode值相同，则两个对象绝对是同一个对象
    *
    * */
}
