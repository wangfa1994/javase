package com.wf.a15输入输出.a02;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderTest {

    public static void main(String[] args) {
        try (
                // 创建字符输入流
                FileReader fr = new FileReader("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a02/FileReaderTest.java")
        ) {
            // 创建一个长度为32的“竹筒”
            char[] cbuf = new char[32];
            // 用于保存实际读取的字符数
            int hasRead = 0;
            // 使用循环来重复“取水”过程
            while ((hasRead = fr.read(cbuf)) > 0) {
                // 取出“竹筒”中水滴（字符），将字符数组转换成字符串输入！
                System.out.print(new String(cbuf, 0, hasRead));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /*
    Reader中包含三个方法
    1. int read()：从输入流中读取单个字符，返回锁读取的字符数据(字符数据可以直接转换为int类型)
    2. int read(char[] cbuf)：从输入流长中最多读取cbuf.length个字符的数据。并将其存储在字符数组cbuf中，返回实际读取的字符数。
    3. int read(char[] cbuf, int off, int len)：从输入流中最多读取len个字符的数据，并将其存储在字符数组cbuf中，放入字符数组cbuf中时，从off位置开始，返回实际读取的字符数
    * */
}
