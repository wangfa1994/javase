package com.wf.a07基础类库.a01;

import java.io.BufferedReader;
import java.io.InputStreamReader;


// 与IO结合读取键盘输入  System.in
public class KeyboardInTest {

    public static void main(String[] args)
            throws Exception {
        // 以System.in节点流为基础，创建一个BufferedReader对象
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        String line = null;
        // 逐行读取键盘输入
        while ((line = br.readLine()) != null) {
            System.out.println("用户键盘输入是:" + line);
        }
    }
}
