package com.wf.a17网络编程.a05aio;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.charset.Charset;

public class SimpleAIOClient {
    static final int PORT = 30000;

    public static void main(String[] args) throws Exception {
        // 用于读取数据的ByteBuffer。
        ByteBuffer buff = ByteBuffer.allocate(1024);
        Charset utf = Charset.forName("utf-8");
        try (
                // ①创建AsynchronousSocketChannel对象
                AsynchronousSocketChannel clientChannel = AsynchronousSocketChannel.open()
        ) {
            // ②连接远程服务器
            clientChannel.connect(new InetSocketAddress("127.0.0.1", PORT)).get();// 必须调用get方法
            buff.clear();
            // ③从clientChannel中读取数据
            clientChannel.read(buff).get();     // 必须调用get方法
            buff.flip();
            // 将buff中内容转换为字符串
            String content = utf.decode(buff).toString();
            System.out.println("服务器信息：" + content);
        }
    }
    /*
    *  必须调用get方法，因为程序在连接远程服务器、读取服务器端数据时，
    * 都没有传入CompletionHandler——因此程序无法通过该监听器在IO操作完成时触发特定的动作，
    * 程序必须调用Future返回值的get()方法，并等到get()方法完成才能确定异步IO操作已经执行完成
    *
    * */
}

