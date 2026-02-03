package com.wf.a15输入输出.a10nio2;

import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/*
*
* Files类是一个高度封装的工具类，它提供了大量的工具方法来完成文件复制、读取文件内容、写入文件内容等功能
*
* Java 8进一步增强了Files工具类的功能，允许开发者使用StreamAPI来操作文件目录和文件内容
* */
public class FilesTest {

    public static void main(String[] args) throws Exception {
        // 复制文件
        Files.copy(Paths.get("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a10nio2/FilesTest.java"), new FileOutputStream("./fengkuangjava6/filesTestCopy.txt"));
        // 判断FilesTest.java文件是否为隐藏文件
        System.out.println("FilesTest.java是否为隐藏文件：" + Files.isHidden(Paths.get("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a10nio2/FilesTest.java")));
        // 一次性读取FilesTest.java文件的所有行
        List<String> lines = Files.readAllLines(Paths.get("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a10nio2/FilesTest.java"), Charset.forName("utf8"));
        System.out.println(lines);
        // 判断指定文件的大小
        System.out.println("FilesTest.java的大小为：" + Files.size(Paths.get("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a10nio2/FilesTest.java")));
        List<String> poem = new ArrayList<>();
        poem.add("水晶潭底银鱼跃");
        poem.add("清徐风中碧竿横");
        // 直接将多个字符串内容写入指定文件中
        Files.write(Paths.get("./fengkuangjava6/pome.txt"), poem, Charset.forName("utf8"));
        // 使用Java 8新增的Stream API列出当前目录下所有文件和子目录
        Files.list(Paths.get(".")).forEach(path -> System.out.println(path));
        // 使用Java 8新增的Stream API读取文件内容
        Files.lines(Paths.get("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a10nio2/FilesTest.java"), Charset.forName("utf8")).forEach(line -> System.out.println(line));
        FileStore cStore = Files.getFileStore(Paths.get("C:"));
        // 判断C盘的总空间，可用空间
        System.out.println("C:共有空间：" + cStore.getTotalSpace());
        System.out.println("C:可用空间：" + cStore.getUsableSpace());
    }

}
