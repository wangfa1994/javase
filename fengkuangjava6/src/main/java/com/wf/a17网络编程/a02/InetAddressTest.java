package com.wf.a17网络编程.a02;

import java.net.InetAddress;

/*
*  InetAddress类用来表示IP地址
* */
public class InetAddressTest {

    public static void main(String[] args) throws Exception {


        // 根据主机名来获取对应的InetAddress实例
        InetAddress ip = InetAddress.getByName("www.crazyit.org");
        // 判断是否可达
        System.out.println("crazyit是否可达：" + ip.isReachable(2000));
        // 获取该InetAddress实例的IP字符串
        System.out.println("对应的IP地址字符串："+ip.getHostAddress());
        System.out.println("获取此IP地址的主机名："+ip.getHostName());
        System.out.println("IP地址的全限定域名："+ip.getCanonicalHostName());
        // 根据原始IP地址来获取对应的InetAddress实例
        InetAddress local = InetAddress.getByAddress(new byte[]{127, 0, 0, 1});
        System.out.println("本机是否可达：" + local.isReachable(5000));
        // 获取该InetAddress实例对应的全限定域名
        System.out.println(local.getCanonicalHostName());

        // 获取本机地址
        InetAddress localHost = InetAddress.getLocalHost();


    }

    /*
    * 使用静态方法获取InetAddress实例
    * 1. public static InetAddress getByName(String host)
    * 2. public static InetAddress getByAddress(String host, byte[] addr)
    * 3. public static InetAddress getLocalHost() 获取本机IP地址对应的InetAddress实例
    *
    * 存在三个实例方法用于InetAddress实例对应的IP地址和主机名
    * 1. String getCanonicalHostName()：获取此IP地址的全限定域名。
    * 2. String getHostAddress()：返回该InetAddress实例对应的IP地址字符串（以字符串形式）。
    * 3. String getHostName()：获取此IP地址的主机名。
    *
    * 存在一个方法用户判断是否可达
    * 1. isReachable()方法，用于测试是否可以到达该地址。该方法将尽最大努力试图到达主机，但防火墙和服务器配置可能阻塞请求
    *
    *
    * */
}
