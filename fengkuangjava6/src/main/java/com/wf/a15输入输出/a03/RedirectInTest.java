package com.wf.a15输入输出.a03;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

/* 将System.in重定向到指定文件，而不是键盘输入 */
public class RedirectInTest {
    public static void main(String[] args) {
        try (
                FileInputStream fis = new FileInputStream("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a03/RedirectInTest.java")
        ) {
            // 将标准输入重定向到fis输入流
            System.setIn(fis);
            // 使用System.in创建Scanner对象，用于获取标准输入
            Scanner sc = new Scanner(System.in);
            // 增加下面一行将只把回车作为分隔符 默认是空格
            sc.useDelimiter("\n");
            // 判断是否还有下一个输入项
            while (sc.hasNext()) {
                // 输出输入项
                System.out.println("键盘输入的内容是：" + sc.next());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /*
    * 程序不会等待用户输入，而是直接输出了RedirectInTest.java文件的内容，这表明程序不再使用键盘作为标准输入，而是使用RedirectInTest.java文件作为标准输入源
    * */
}
