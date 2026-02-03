package com.wf.a15输入输出.a09nio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.CharBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;


/*
 * Channel类的使用
 * */

public class FileChannelTest {

    public static void main(String[] args) {
        File f = new File("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a09nio/FileChannelTest.java");
        try (
                // 创建FileInputStream，以该文件输入流创建FileChannel
                FileChannel inChannel = new FileInputStream(f).getChannel();
                // 以文件输出流创建FileBuffer，用以控制输出
                FileChannel outChannel = new FileOutputStream("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a09nio/FileChannelTest.txt").getChannel();
        ) {
            // 将FileChannel里的全部数据映射成ByteBuffer
            MappedByteBuffer buffer = inChannel.map(FileChannel.MapMode.READ_ONLY, 0, f.length());
            // 使用UTF_8的字符集来创建解码器
            Charset charset = StandardCharsets.UTF_8;
            // 直接将buffer里的数据全部输出
            outChannel.write(buffer);     // ②
            // 再次调用buffer的clear()方法，复原limit、position的位置
            buffer.clear();
            // 创建解码器(CharsetDecoder)对象
            CharsetDecoder decoder = charset.newDecoder();
            // 使用解码器将ByteBuffer转换成CharBuffer
            CharBuffer charBuffer = decoder.decode(buffer);
            // CharBuffer的toString方法可以获取对应的字符串
            System.out.println(charBuffer);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /*
    * Channel中最常用的三类方法是map()、read()和write()，
    * 其中map()方法用于将Channel对应的部分或全部数据映射成ByteBuffer；
    * 而read()或write()方法都有一系列重载形式，这些方法用于从Buffer中读取数据或向Buffer中写入数据
    *
    *
    *  public abstract MappedByteBuffer map(MapMode mode, long position, long size)throws IOException
    *  第一个参数执行映射时的模式，分别有只读、读写等模式；而第二个、第三个参数用于控制将Channel的哪些数据映射成ByteBuffer
    * */
}
