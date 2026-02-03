package com.wf.a15输入输出.a10nio2;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class FileVisitorTest {

    public static void main(String[] args)
            throws Exception {

        Path path = Paths.get(System.getProperty("user.dir"),"fengkuangjava6");
        // 遍历g:\publish\codes\15目录下的所有文件和子目录 Paths.get("g:", "publish", "codes", "15")
        Files.walkFileTree(path, new SimpleFileVisitor<Path>() {
                    // 访问文件时候触发该方法
                    @Override
                    public FileVisitResult visitFile(Path file
                            , BasicFileAttributes attrs) throws IOException {
                        System.out.println("正在访问：" + file + " 文件_文件");
                        // 找到了FileInputStreamTest.java文件
                        if (file.endsWith("FileInputStreamTest.java")) {
                            System.out.println("--已经找到目标文件--");
                            return FileVisitResult.TERMINATE;
                        }
                        return FileVisitResult.CONTINUE;
                    }

                    // 开始访问目录时触发该方法
                    @Override
                    public FileVisitResult preVisitDirectory(Path dir
                            , BasicFileAttributes attrs) throws IOException {
                        System.out.println("正在访问：" + dir + " 路径_路径");
                        return FileVisitResult.CONTINUE;
                    }
                });
    }

}
