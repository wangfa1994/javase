package com.wf.a07基础类库.a01;

import java.io.File;
import java.util.Scanner;

// 使用scanner读取file
public class ScannerFileTest {

    public static void main(String[] args) throws Exception {


        // 将一个File对象作为Scanner的构造器参数，Scanner读取文件内容
        Scanner sc = new Scanner(new File("ScannerFileTest.java")); // 这种模式直接定位到当前项目目录
        System.out.println("ScannerFileTest.java文件内容如下：");
        // 判断是否还有下一行
        while (sc.hasNextLine()) {
            // 输出文件中的下一行
            System.out.println(sc.nextLine());
        }
    }
}
