package com.wf.a17网络编程.a03.tcp.a04halfclose;

import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

/*
* 半关闭方法的用法
* */
public class Client {
    public static void main(String[] args)
            throws Exception
    {
        Socket s = new Socket("localhost" , 30000);
        Scanner scan = new Scanner(s.getInputStream());
        while (scan.hasNextLine())
        {
            System.out.println(scan.nextLine());
        }
        PrintStream ps = new PrintStream(s.getOutputStream());
        ps.println("客户端的第一行数据");
        ps.println("客户端的第二行数据");
        ps.close();
        scan.close();
        s.close();
    }
}
