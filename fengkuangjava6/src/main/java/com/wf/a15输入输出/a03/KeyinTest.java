package com.wf.a15输入输出.a03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 *  System.in代表标准输入，即键盘输入，但这个标准输入流是InputStream类的实例，使用不太方便，
 * 而且键盘输入内容都是文本内容，所以可以使用InputStreamReader将其转换成字符输入流，
 * 普通的Reader读取输入内容时依然不太方便，可以将普通的Reader再次包装成BufferedReader，
 * 利用BufferedReader的readLine()方法可以一次读取一行内容
 * BufferedReader 是阻塞的
 * */
public class KeyinTest {

    public static void main(String[] args) {
        try (
                // 将Sytem.in对象转换成Reader对象
                InputStreamReader reader = new InputStreamReader(System.in);
                // 将普通Reader包装成BufferedReader
                BufferedReader br = new BufferedReader(reader)
        ) {
            String line = null;
            // 采用循环方式来一行一行的读取
            while ((line = br.readLine()) != null) {
                // 如果读取的字符串为"exit"，程序退出
                if (line.equals("exit")) {
                    System.exit(1);
                }
                // 打印读取的内容
                System.out.println("输入内容为:" + line);
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    /*
    * BufferedReader流具有缓冲功能，它可以一次读取一行文本——以换行符为标志，如果它没有读到换行符，则程序阻塞，等到读到换行符为止。
    * 运行上面程序可以发现这个特征，在控制台执行输入时，只有按下回车键，程序才会打印出刚刚输入的内容
    *
    * */
}
