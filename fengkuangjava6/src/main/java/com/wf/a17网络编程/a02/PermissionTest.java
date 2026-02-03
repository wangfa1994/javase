package com.wf.a17网络编程.a02;

import java.io.FilePermission;
import java.net.SocketPermission;
import java.security.Permission;
import java.util.PropertyPermission;

// 权限体系
public class PermissionTest {
    public static void main(String[] args) {



        // 文件系统访问权限 ---- 控制文件访问
        Permission fileRead = new FilePermission("/path/to/file.txt", "read");
        Permission fileAll = new FilePermission("/home/user/-", "read,write,delete"); // 递归权限
        //  网络权限 ---- 控制原始套接字访问（比URLPermission更底层）
        Permission socketConnect = new SocketPermission("example.com:80", "connect");
        Permission socketAccept = new SocketPermission("localhost:8080", "accept,listen");
        // 控制系统属性访问
        Permission propRead = new PropertyPermission("user.home", "read");
        Permission propWrite = new PropertyPermission("java.version", "write");
        // 控制运行时操作
        Permission exec = new RuntimePermission("exec");
        Permission exitVM = new RuntimePermission("exitVM");
        Permission setFactory = new RuntimePermission("setFactory");

        // 权限体系的核心关系
        /*Permission permission = new URLPermission("https://example.com/api", "GET");
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(permission); // 这里进行权限检查
        }*/
    }
}
