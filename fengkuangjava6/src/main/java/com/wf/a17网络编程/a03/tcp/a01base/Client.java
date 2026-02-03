package com.wf.a17网络编程.a03.tcp.a01base;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;

/* 客户端
*  简单的网络通信程序为例来介绍基于TCP协议的网络通信
*
* */
public class Client {
    public static void main(String[] args) throws IOException {

        connectionBase();
        System.out.println("带超时的连接");
        connectionSocket();
    }


    public static void connectionBase() throws IOException {

        Socket socket = new Socket("127.0.0.1", 30000);   // 连接到我们的ServerSocket
        // 将Socket对应的输入流包装成BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        // 进行普通IO操作
        String line = br.readLine(); //  读取数据是阻塞的 IO都是阻塞的
        System.out.println("来自服务器的数据：" + line);
        // 关闭输入流、socket
        br.close();
        socket.close();
    }



    /*
    * Socket连接服务器时指定超时时长
    * */
    public static void connectionSocket() throws IOException {
        Socket socket = new Socket();
        // 程序可能不想让读取服务器数据的进程一直阻塞，而是希望当读取操作超过合理时间之后，系统自动认为该操作失败，这个合理时间就是超时时长
        socket.setSoTimeout(300);
        // 这个是链接超时设置
        socket.connect(new InetSocketAddress("127.0.0.1", 30000),1000);
        // 指定连接超时时间，经过指定时间后，如果该Socket还未连接到远程服务器，则系统认为该Socket连接超时
        /*
        *  Socket的所有构造器里都没有提供指定超时时长的参数，
        * 所以程序应该先创建一个无连接的Socket，再调用Socket的connect()方法来连接远程服务器，而connect()方法就可以接收一个超时时长参数。
        * */

        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        // 进行普通IO操作
        String line = br.readLine(); // 读取数据是阻塞的 IO都是阻塞的
        System.out.println("来自服务器的数据：" + line);
        // 关闭输入流、socket
        br.close();
        socket.close();
    }


}

