package com.wf.a15输入输出.a03;

import java.io.FileReader;
import java.io.IOException;
import java.io.PushbackReader;

// 推回流的使用方式
public class PushbackTest {

    public static void main(String[] args) {
        // 找出程序中的"new PushbackReader"字符串，当找到该字符串后，程序只是打印出目标字符串之前的内容
        try (
                // 创建一个PushbackReader对象，指定推回缓冲区的长度为64
                PushbackReader pr = new PushbackReader(new FileReader("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a03/PushbackTest.java"), 64)
        ) {
            char[] buf = new char[32];
            // 用以保存上次读取的字符串内容
            String lastContent = "";
            int hasRead = 0;
            // 循环读取文件内容
            while ((hasRead = pr.read(buf)) > 0) {
                // 将读取的内容转换成字符串
                String content = new String(buf, 0, hasRead);
                int targetIndex = 0;
                // 将上次读取的字符串和本次读取的字符串拼起来，
                // 查看是否包含目标字符串, 如果包含目标字符串
                if ((targetIndex = (lastContent + content)
                        .indexOf("new PushbackReader")) > 0) {

                    pr.unread((lastContent + content).toCharArray()); // // 将本次内容和上次内容一起推回缓冲区,将指定内容推回到推回缓冲区
                    // 重新定义一个长度为targetIndex的char数组
                    if (targetIndex > 32) {
                        buf = new char[targetIndex];
                    }

                    pr.read(buf, 0, targetIndex); // // 再次读取指定长度的内容（就是目标字符串之前的内容）再次调用read()方法时，实际上只是读取了推回缓冲区的部分内容，从而实现了只打印目标字符串前面内容的功能
                    // 打印读取的内容
                    System.out.print(new String(buf, 0, targetIndex));
                    System.exit(0);
                } else {
                    // 打印上次读取的内容
                    System.out.print(lastContent);
                    // 将本次内容设为上次读取的内容
                    lastContent = content;
                }
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}
