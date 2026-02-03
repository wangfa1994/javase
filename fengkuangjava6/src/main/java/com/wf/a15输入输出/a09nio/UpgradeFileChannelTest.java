package com.wf.a15输入输出.a09nio;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;

/*
 * 习惯了传统IO的“用竹筒多次重复取水”的过程，或者担心Channel对应的文件过大
 * 使用map()方法一次将所有的文件内容映射到内存中引起性能下降，
 * 也可以使用Channel和Buffer传统的“用竹筒多次重复取水”的方式
 * */
public class UpgradeFileChannelTest {

    public static void main(String[] args)
            throws IOException {
        try (
                // 创建文件输入流
                FileInputStream fis = new FileInputStream("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a09nio/UpgradeFileChannelTest.java");
                // 创建一个FileChannel
                FileChannel fcin = fis.getChannel()
        ) {
            // 定义一个ByteBuffer对象，用于重复取水
            ByteBuffer bbuff = ByteBuffer.allocate(256);
            // 将FileChannel中数据放入ByteBuffer中
            while (fcin.read(bbuff) != -1) {

                // 锁定Buffer的空白区
                bbuff.flip();

                // 创建Charset对象
                Charset charset = StandardCharsets.UTF_8;
                // 创建解码器(CharsetDecoder)对象
                CharsetDecoder decoder = charset.newDecoder();
                // 将ByteBuffer的内容转码
                CharBuffer cbuff = decoder.decode(bbuff);
                System.out.print(cbuff);

                // 将Buffer初始化，为下一次读取数据做准备
                bbuff.clear();
            }
        }
    }
}
