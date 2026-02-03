package com.wf.a17网络编程.a04nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.charset.Charset;

/*
 *  1.4版本的NIO 实现TCP
 * 1. Selector抽象类：
 *       它是SelectableChannel对象的多路复用器，所有希望采用非阻塞方式进行通信的Channel都应该注册到Selector对象。
 *       可以通过调用此类的open()静态方法来创建Selector实例，该方法将使用系统默认的Selector来返回新的Selector.
 *       Selector可以同时监控多个SelectableChannel的IO状况，是非阻塞IO的核心,一个Selector实例有三个SelectionKey
 *       1. 所有的SelectionKey集合：代表了注册在该Selector上的Channel，这个集合可以通过keys()方法返回
 *       2. 被选择的SelectionKey集合：代表了所有可通过select()方法获取的、需要进行IO处理的Channel，这个集合可以通过selectedKeys()返回
 *       3. 被取消的SelectionKey集合：代表了所有被取消注册关系的Channel，在下一次执行select()方法时，这些Channel对应的SelectionKey会被彻底删除，程序通常无须直接访问该集合
 *
 *      selector.select() : 监控所有注册的Channel，当它们中间有需要处理的IO操作时，该方法返回，并将对应的SelectionKey加入被选择的SelectionKey集合中，该方法返回这些Channel的数量
 *      selector.select(15000) ： 带超时时间的select操作
 *      selector.selectNow()：执行一个立即返回的select()操作，相对于无参数的select()方法而言，该方法不会阻塞线程
 *      selector.wakeup()：使一个还未返回的select()方法立刻返回
 *
 * 2. SelectableChannel 抽象类
 *      它代表可以支持非阻塞IO操作的Channel对象，它可被注册到Selector上，这种注册关系由SelectionKey实例表示。
 *      存在SocketChannel，ServerSocketChannel实现类
 *      serverSocketChannel.register(selector, SelectionKey.OP_ACCEPT)将当前Channel注册到Selector上。
 * SelectableChannel对象支持阻塞和非阻塞两种模式（所有的Channel默认都是阻塞模式），必须使用非阻塞模式才可以利用非阻塞IO操作
 *      serverSocketChannel.configureBlocking(false)：设置是否采用阻塞模式
 *      serverSocketChannel.isBlocking()：返回该Channel是否是阻塞模式
 * 不同的SelectableChannel所支持的操作不一样，selectableChannel.validOps返回一个整数值，表示这个Channel所支持的IO操作
 *      serverSocketChannel.isRegistered()：返回该Channel是否已注册在一个或多个Selector上
        server.keyFor(selector): 返回该Channel和selSelector之间的注册关系，如果不存在注册关系，则返回null
 *
 * 3. SelectionKey 抽象类
 *         该对象代表SelectableChannel和Selector之间的注册关系
 *         存在静态常量定义了4种IO操作:OP_READ(1),OP_WRITE(4),OP_CONNECT(8),OP_ACCEPT(16),任意2个、3个、4个进行按位或的结果和相加的结果相等,任意2个、3个、4个相加的结果总是互不相同系统可以根据validOps() 方 法的返回值确定该SelectableChannel支持的操作。例如返回5，即可知道它支持读（1）和写（4）
 *
 * 4. ServerSocketChannel抽象类
 *           继承了SelectableChannel抽象类
 *          支持非阻塞操作，对应于java.net.ServerSocket 这个类，只支持OP_ACCEPT操作。该类也提供了accept()方法，功能相当于ServerSocket提供的accept()方法.在默认情况下是阻塞的，需要设置参数才能变成不是阻塞的
 *
 * 5. SocketChannel 抽象类
 *      1. 继承了SelectableChannel抽象类
 *      2. 支持非阻塞操作，对应于java.net.Socket这个类，支持OP_CONNECT、OP_READ和OP_WRITE操作
 *      3. 实现了 ByteChannel接口， ScatteringByteChannel 接口，GatheringByteChannel接口，所以可以直接通过SocketChannel来读写ByteBuffer对象。
 *
 *
 *
 * */
public class NServer {
    // 用于检测所有Channel状态的Selector
    private Selector selector = null;
    static final int PORT = 30000;
    // 定义实现编码、解码的字符集对象
    private Charset charset = Charset.forName("UTF-8");

    public void init() throws IOException {
        selector = Selector.open();
        // 通过open方法来打开一个未绑定的ServerSocketChannel实例
        ServerSocketChannel server = ServerSocketChannel.open();
        InetSocketAddress isa = new InetSocketAddress("127.0.0.1", PORT);
        // 将该ServerSocketChannel绑定到指定IP地址上，类似FileChannel绑定在文件上
        server.bind(isa);
        // 设置ServerSocket以非阻塞方式工作
        server.configureBlocking(false);
        // 将server注册到指定Selector对象
        SelectionKey register = server.register(selector, SelectionKey.OP_ACCEPT);
        while (selector.select() > 0) { // 返回需要处理的IO的数量，没有数据的时候会进行阻塞
            // 依次处理selector上的每个已选择的SelectionKey
            for (SelectionKey sk : selector.selectedKeys()) {
                // 从selector上的已选择Key集中删除正在处理的SelectionKey,为什么要删除？这里删除的只是被选择的SelectionKey集合，这个集合需要手动处理，每次有需要处理的都会添加到这个集合，如果不删除，会造成重复处理
                selector.selectedKeys().remove(sk);      // 开始处理指定的SelectionKey之后，立即从该Selector上被选择的SelectionKey集合中删除该SelectionKey，
                // 如果sk对应的Channel包含客户端的连接请求  服务器端的Selector仅需要监听两种操作：连接和读数据
                if (sk.isAcceptable())        // 表示连接
                {
                    // 调用accept方法接受连接，产生服务器端的SocketChannel
                    SocketChannel sc = server.accept();
                    // 设置采用非阻塞模式
                    sc.configureBlocking(false);
                    // 将该SocketChannel也注册到selector
                    sc.register(selector, SelectionKey.OP_READ);
                    // 将sk对应的Channel设置成准备接受其他请求
                    sk.interestOps(SelectionKey.OP_ACCEPT);
                }
                // 如果sk对应的Channel有数据需要读取
                if (sk.isReadable())     // 表示读数据
                {
                    // 获取该SelectionKey对应的Channel，该Channel中有可读的数据
                    SocketChannel sc = (SocketChannel) sk.channel();
                    // 定义准备执行读取数据的ByteBuffer
                    ByteBuffer buff = ByteBuffer.allocate(1024);
                    String content = "";
                    // 开始读取数据
                    try {
                        while (sc.read(buff) > 0) {
                            buff.flip();
                            content += charset.decode(buff);
                        }
                        // 打印从该sk对应的Channel里读取到的数据
                        System.out.println("读取的数据：" + content);
                        // 将sk对应的Channel设置成准备下一次读取
                        sk.interestOps(SelectionKey.OP_READ);
                    }
                    // 如果捕捉到该sk对应的Channel出现了异常，即表明该Channel
                    // 对应的Client出现了问题，所以从Selector中取消sk的注册
                    catch (IOException ex) {
                        // 从Selector中删除指定的SelectionKey
                        sk.cancel();
                        if (sk.channel() != null) {
                            sk.channel().close();
                        }
                    }
                    // 如果content的长度大于0，即聊天信息不为空
                    if (content.length() > 0) {
                        // 遍历该selector里注册的所有SelectionKey
                        for (SelectionKey key : selector.keys()) {
                            // 获取该key对应的Channel
                            Channel targetChannel = key.channel();
                            // 如果该channel是SocketChannel对象
                            if (targetChannel instanceof SocketChannel) {
                                // 将读到的内容写入该Channel中
                                SocketChannel dest = (SocketChannel) targetChannel;
                                dest.write(charset.encode(content));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args)
            throws IOException {
        new NServer().init();
    }

    /*
    *  使用NIO来实现服务器端时，无须使用List来保存服务器端所有的SocketChannel，因为所有的SocketChannel都已注册到指定的Selector对象
    * */
}
