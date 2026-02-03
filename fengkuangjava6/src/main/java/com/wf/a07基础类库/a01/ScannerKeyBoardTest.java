package com.wf.a07基础类库.a01;

import java.util.Scanner;

// scanner 的默认使用方法
public class ScannerKeyBoardTest {

    public static void main(String[] args) {
        hasNextXxx();
        System.out.println("==================");
        // System.in代表标准输入，就是键盘输入 Scanner使用空白（包括空格、Tab空白、回车）作为多个输入项之间的分隔符  hello word 会被当做两个输入
        Scanner sc = new Scanner(System.in);
        // 增加下面一行将只把回车作为分隔符 这样的话就修改了默认分隔符  hello word 会被当做一个输入
        sc.useDelimiter("\n");
        // 判断是否还有下一个输入项
        while (sc.hasNext()) {
            // 输出输入项
            System.out.println("键盘输入的内容是：" + sc.next());
        }
    }
    /*
     *  Scanner主要提供了两个方法来扫描输入
     *   1. hasNextXxx()：是否还有下一个输入项，其中Xxx可以是Int、Long等代表基本数据类型的字符串。如果只是判断是否包含下一个字符串，则直接使用hasNext()
     *   2. nextXxx()：获取下一个输入项。Xxx的含义与前一个方法中的Xxx相同。
     *
     * */


    public static void hasNextXxx() {
        // System.in代表标准输入，就是键盘输入
        Scanner sc = new Scanner(System.in);
        // 判断是否还有下一个long型整数
        while (sc.hasNextLong()) {
            // 输出输入项
            System.out.println("键盘输入的内容是：" + sc.nextLong());
        }
    }
}
