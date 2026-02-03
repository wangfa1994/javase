package com.wf.a17网络编程.a05aio;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousChannelGroup;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// 使用AIO实现非阻塞通信

// 最简单、最少的步骤来实现一个基于AsynchronousServerSocketChannel的服务器端
public class SimpleAIOServer {
    static final int PORT = 30000;

    public static void main(String[] args)
            throws Exception {
        try (
                // 调用它的open()静态方法创建一个未监听端口的AsynchronousServerSocketChannel
                AsynchronousServerSocketChannel serverChannel = AsynchronousServerSocketChannel.open();
        ) {
            AsynchronousServerSocketChannel.open(AsynchronousChannelGroup.withCachedThreadPool(Executors.newSingleThreadExecutor(),10));

            // 调用AsynchronousServerSocketChannel的bind()方法指定该Channel在指定地址、指定端口监听。
            serverChannel.bind(new InetSocketAddress("127.0.0.1",PORT));
            while (true) {
                // ③采用循环接受来自客户端的连接
                Future<AsynchronousSocketChannel> future = serverChannel.accept();

                // 获取连接完成后返回的AsynchronousSocketChannel
                AsynchronousSocketChannel socketChannel = future.get();
                // 执行输出。
                socketChannel.write(ByteBuffer.wrap("欢迎你来自AIO的世界！".getBytes("UTF-8"))).get();
            }
        }
    }
}
