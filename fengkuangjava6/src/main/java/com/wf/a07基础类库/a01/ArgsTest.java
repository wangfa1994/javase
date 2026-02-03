package com.wf.a07基础类库.a01;

public class ArgsTest {


    public static void main(String[] args) {
        // 输出args数组的长度  使用  program arguments 进行指定参数 利用空格来区分参数，如果参数带空格，用引号扩起来
        System.out.println(args.length);
        // 遍历args数组的每个元素
        for (String arg : args) {
            System.out.println(arg);
        }
    }

}
