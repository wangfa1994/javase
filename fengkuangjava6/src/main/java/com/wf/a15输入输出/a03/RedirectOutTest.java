package com.wf.a15输入输出.a03;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

/*
 * 通过重定向标准输出流，将System.out的输出重定向到文件输出，而不是在屏幕上输出
 * */
public class RedirectOutTest {
    public static void main(String[] args) {
        try (
                // 一次性创建PrintStream输出流
                PrintStream ps = new PrintStream(new FileOutputStream("./fengkuangjava6/out.txt"))
        ) {
            // 将标准输出重定向到ps输出流
            System.setOut(ps);
            // 向标准输出输出一个字符串
            System.out.println("普通字符串");
            // 向标准输出输出一个对象
            System.out.println(new RedirectOutTest());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
