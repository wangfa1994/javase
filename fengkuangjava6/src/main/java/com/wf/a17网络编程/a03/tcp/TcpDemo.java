package com.wf.a17网络编程.a03.tcp;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpDemo {
    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(3000);
        while (true){
            // 每当接收到客户端Socket的请求时，服务端也会对应产生一个Socket
            Socket accept = serverSocket.accept();
            // 得到Socket之后，就可以使用Socket进行通信了
        }
    }
}
