package com.wf.security;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/*
*  java 的安全体系 SecurityManager 和  Permission 接口
* */
public class Main {


    static {
        // 可选：在类加载时检查安全管理器状态
        SecurityManager sm = System.getSecurityManager();
        if (sm == null) {
            System.err.println("警告: 安全管理器未启用!");
        } else {
            System.out.println("安全管理器运行中: " + sm.getClass().getName());
        }
    }

    // 配置jvm 参数  -Djava.security.manager -Djava.security.policy=java7/src/main/java/com/wf/security/security.policy
    public static void main(String[] args) {
        try {
            System.out.println("应用程序启动...");

            // 测试受限操作（应该被安全管理器阻止）
            testRestrictedOperations();

            // 测试文件操作（应该在策略文件中允许）
            testFileOperations();

            // 测试网络操作（应该在策略文件中允许）
            //testNetworkOperations();



        } catch (SecurityException e) {
            System.err.println("安全异常: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("其他异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void testFileOperations() {
        try {
            File tempFile = new File("/tmp/test_" + System.currentTimeMillis() + ".txt");
            try (FileWriter writer = new FileWriter(tempFile)) {
                writer.write("测试数据");
            }
            System.out.println("文件创建成功: " + tempFile.getAbsolutePath());
            tempFile.delete();
        } catch (SecurityException e) {
            System.err.println("文件操作被拒绝: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO异常: " + e.getMessage());
        }
    }



    private static void testRestrictedOperations() {
        try {
            // 尝试读取系统属性（可能被限制）
            String javaHome = System.getProperty("java.home");
            System.out.println("Java Home: " + javaHome);

            // 尝试执行系统命令（应该被阻止）
            if (System.getSecurityManager() != null) {
                Runtime.getRuntime().exec("ls /");
                System.out.println("系统命令执行成功");
            }

        } catch (SecurityException e) {
            System.err.println("受限操作被阻止: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("命令执行失败: " + e.getMessage());
        }
    }



    /*private static void testNetworkOperations() {
        try {
            URL url = new URL("https://api.example.com/data");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // 检查网络权限
            SecurityManager sm = System.getSecurityManager();
            if (sm != null) {
                sm.checkPermission(new URLPermission(url.toString(), "GET"));
            }

            System.out.println("网络连接权限检查通过");
            // 实际连接逻辑...

        } catch (SecurityException e) {
            System.err.println("网络操作被拒绝: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("网络IO异常: " + e.getMessage());
        }
    }*/
}
