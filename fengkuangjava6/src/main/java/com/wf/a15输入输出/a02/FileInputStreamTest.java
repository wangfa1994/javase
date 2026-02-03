package com.wf.a15输入输出.a02;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* InputStream 的使用  */
public class FileInputStreamTest {

    public static void main(String[] args) throws IOException {
        // 创建字节输入流
        InputStream fis = new FileInputStream(
                "./fengkuangjava6/src/main/java/com/wf/a15输入输出/a02/FileInputStreamTest.java");
        // 创建一个长度为1024的“竹筒”
        byte[] bbuf = new byte[1024]; // 将1024改成4，会出现乱码
        // 用于保存实际读取的字节数
        int hasRead = 0;
        // 使用循环来重复“取水”过程
        while ((hasRead = fis.read(bbuf)) > 0) {
            // 取出“竹筒”中水滴（字节），将字节数组转换成字符串输入！
            System.out.print(new String(bbuf, 0, hasRead));
        }
        // 关闭文件输入流，放在finally块里更安全
        fis.close();
    }
    /**
     * InputStream 存在三个方法
     * 1. int read()：从输入流中读取单个字节，返回所读取的字节数据，字节数据可以直接转换为int类型。
     * 2. int read(byte[] b)：从输入流中最多读取b.length个字节的数据，并将其存储在字节数组b中，返回实际读取的字节数。
     * 3. int read(byte[],int off,int len): 从输入流中最多读取len个字节的数据，并将其存储在字节数组b中，放入数组b中时，从off位置开始，返回实际读取的字节数
     */

    /**
     *  支持以下方法用于来移动记录指针
     *   void mark(int readAheadLimit)：在记录指针当前位置记录一个标记（mark）
     *   boolean markSupported()：判断此输入流是否支持mark()操作，即是否支持记录标记
     *   void reset()：将此流的记录指针重新定位到上一次记录标记（mark）的位置
     *   long skip(long n)：记录指针向前移动n 个字节/字符
     *
     */

    /*
    如果创建较小长度的字节数组，程序运行时在输出中文注释时就可能出现乱码,
    这是因为本文件保存时采用的是utf-8编码方式，在这种方式下，每个中文字符占4字节，
    如果read()方法读取时只读到了半个中文字符，这将导致乱码
    * */

    /*
    使用了fis.close()来关闭该文件输入流
    程序里打开的文件IO资源不属于内存里的资源，垃圾回收机制无法回收该资源，所以应该显式关闭文件IO资源
    Java 7改写了所有的IO资源类，它们都实现了AutoCloseable接口，因此都可通过自动关闭资源的try语句来关闭这些IO流
    *
    * */
}
