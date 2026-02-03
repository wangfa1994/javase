package com.wf.a15输入输出.a02;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamTest {

    public static void main(String[] args)
    {
        try(
                // 创建字节输入流
                FileInputStream fis = new FileInputStream(
                        "./fengkuangjava6/src/main/java/com/wf/a15输入输出/a02/FileOutputStreamTest.java");
                // 创建字节输出流
                FileOutputStream fos = new FileOutputStream("./fengkuangjava6/newFile.txt"))
        {
            byte[] bbuf = new byte[32];
            int hasRead = 0;
            // 循环从输入流中取出数据
            while ((hasRead = fis.read(bbuf)) > 0 )
            {
                // 每读取一次，即写入文件输出流，读了多少，就写多少。
                fos.write(bbuf , 0 , hasRead);
            }
        }
        catch (IOException ioe)
        {
            ioe.printStackTrace();
        }
    }

    /*
    * 用Java的IO流执行输出时，不要忘记关闭输出流，关闭输出流除可以保证流的物理资源被回收之外，
    * 可能还可以将输出流缓冲区中的数据flush到物理节点里
    *
    *
    * */
}
