package com.wf.a17网络编程.a03.tcp.a02runnable;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
* 服务器端只负责接收客户端Socket的连接请求，每当客户端Socket连接到该ServerSocket之后
* 程序将对应Socket加入socketList集合中保存，并为该Socket启动一个线程，该线程负责处理该Socket所有的通信任务
*
* */
public class MyServer {
    // 定义保存所有Socket的ArrayList，并将其包装为线程安全的
    public static List<Socket> socketList = Collections.synchronizedList(new ArrayList<>());
    public static void main(String[] args)
            throws IOException
    {
        ServerSocket ss = new ServerSocket(30000);
        while(true)
        {
            // 此行代码会阻塞，将一直等待别人的连接
            Socket s = ss.accept();
            socketList.add(s);
            // 每当客户端连接后启动一条ServerThread线程为该客户端服务
            new Thread(new ServerThread(s)).start();
        }
    }
}