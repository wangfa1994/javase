package com.wf.security;

import java.security.Permission;

public class MyCustomSecurityManager extends SecurityManager {

    @Override
    public void checkPermission(Permission perm) {
        // 记录权限检查
        System.out.println("检查权限: " + perm);
        super.checkPermission(perm);
    }

    @Override
    public void checkRead(String file) {
        System.out.println("检查文件读取: " + file);
        // 特别限制某些敏感文件
        if (file.contains("/etc/passwd") || file.contains("/etc/shadow")) {
            throw new SecurityException("访问敏感文件被拒绝: " + file);
        }
        super.checkRead(file);
    }

    @Override
    public void checkConnect(String host, int port) {
        System.out.println("检查网络连接: " + host + ":" + port);
        // 限制连接到内部网络
        if (host.startsWith("192.168.") || host.startsWith("10.")) {
            throw new SecurityException("连接到内部网络被拒绝: " + host);
        }
        super.checkConnect(host, port);
    }
}