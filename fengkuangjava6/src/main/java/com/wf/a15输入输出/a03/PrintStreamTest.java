package com.wf.a15输入输出.a03;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

/* 使用处理流来进行包装节点流
PrintStream类的输出功能非常强大，通常如果需要输出文本内容，都应该将输出流包装成PrintStream后进行输出
* */
public class PrintStreamTest {

    public static void main(String[] args) {
        try (
                FileOutputStream fos = new FileOutputStream("fengkuangjava6/test.txt"); // 节点输出流，直接和文件关联
                PrintStream ps = new PrintStream(fos); // 进行节点流包装成处理流，然后直接向处理流操作
        ) {
            // 使用PrintStream执行输出
            ps.println("普通字符串");
            // 直接使用PrintStream输出对象
            ps.println(new PrintStreamTest());

            // 操作完之后直接查看对应的文件，发现数据已经写入到文件中了，我们操作的是处理流，但是处理流会桥接到字节流上面进行操作。
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    /*
    *  在使用处理流包装了底层节点流之后，关闭输入/输出流资源时，只要关闭最上层的处理流即可。
    *  关闭最上层的处理流时，系统会自动关闭被该处理流包装的节点流
    * */

}
