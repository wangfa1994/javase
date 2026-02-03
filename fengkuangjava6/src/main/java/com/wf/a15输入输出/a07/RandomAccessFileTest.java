package com.wf.a15输入输出.a07;

import java.io.IOException;
import java.io.RandomAccessFile;


/*
 * RandomAccessFile是Java输入/输出流体系中功能最丰富的文件内容访问类，它提供了众多的方法来访问文件内容，
 * 它既可以读取文件内容，也可以向文件输出数据。与普通的输入/输出流不同的是，RandomAccessFile支持“随机访问”的方式，程序可以直接跳转到文件的任意地方来读写数据。
 * 只能读写文件，不能读写其他IO节点
 *
 * */
public class RandomAccessFileTest {

    public static void main(String[] args) {

//        rModel();
        rwModel();
    }

    private static void rModel() {
        try (
                // 存在四种读写模式，以只读的方式打开文件
                RandomAccessFile raf = new RandomAccessFile("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a07/RandomAccessFileTest.java", "r")
        ) {
            // 获取RandomAccessFile对象文件指针的位置，初始位置是0
            System.out.println("RandomAccessFile的文件指针的初始位置：" + raf.getFilePointer());
            // 移动raf的文件记录指针的位置，打印的数据不是从头开始打印，而是从100处开始打印
            raf.seek(100);
            byte[] bbuf = new byte[1024];
            // 用于保存实际读取的字节数
            int hasRead = 0;
            // 使用循环来重复“取水”过程
            while ((hasRead = raf.read(bbuf)) > 0) {
                // 取出“竹筒”中水滴（字节），将字节数组转换成字符串输入！
                System.out.print(new String(bbuf, 0, hasRead));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /*
     * RandomAccessFile对象也包含了一个记录指针，用以标识当前读写处的位置，当程序新创建一个RandomAccessFile对象时，该对象的文件记录指针位于文件头（也就是0处）
     * 当读/写了n 个字节后，文件记录指针将会向后移动 n 个字节。
     * 除此之外，RandomAccessFile可以自由移动该记录指针，既可以向前移动，也可以向后移动。RandomAccessFile包含了如下两个方法来操作文件记录指针
     * 1. long getFilePointer()：返回文件记录指针的当前位置
     * 2. void seek(long pos)：将文件记录指针定位到pos位置
     *
     * 即可读又可写，所以包含read 和writer方法
     *
     * "r" ：以只读方式打开文件。如果试图对该RandomAccessFile执行写入方法，都将抛出IOException异常
     * "rw"：以读、写方式打开指定文件。如果该文件尚不存在，则尝试创建该文件
     * "rws"：以读、写方式打开指定文件。相对于"rw"模式，还要求对文件的内容或元数据的每个更新都同步写入到底层存储设备。
     * "rwd"：以读、写方式打开指定文件。相对于"rw"模式，还要求对文件内容的每个更新都同步写入到底层存储设备
     *
     * */


    public static void rwModel() {
        try (
                //以读、写方式打开一个RandomAccessFile对象
                RandomAccessFile raf = new RandomAccessFile("./fengkuangjava6/out.txt", "rw")
        ) {
            //将记录指针移动到out.txt文件的最后
            raf.seek(raf.length());
            raf.write("追加的内容！\r\n".getBytes());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
