package com.wf.a17网络编程.a02;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class UrlTest {

    public static void main(String[] args) throws IOException {
        URL url = new URL("https://gips1.baidu.com/it/u=4145892829,4274953263&fm=3074&app=3074&f=PNG?w=2560&h=1440");
        System.out.println("获取该URL的主机名：" + url.getHost());
        System.out.println("获取该URL的资源名：" + url.getFile());
        System.out.println("获取该URL的路径部分：" + url.getPath());
        System.out.println("获取该URL的端口号：" + url.getPort());
        System.out.println("获取该URL的协议名称：" + url.getProtocol());
        System.out.println("获取该URL的查询字符串部分：" + url.getQuery());


        InputStream inputStream = url.openStream(); // 打开与此URL的连接，并返回一个用于读取该URL资源的InputStream
        File file = new File("D:/baiduPic.PNG");
        byte[] bytes = inputStream.readAllBytes();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(bytes, 0, bytes.length);


        URLConnection urlConnection = url.openConnection(); // 返回一个URLConnection对象，它代表了与URL所引用的远程对象的连接
        //InputStream inputStream1 = urlConnection.getInputStream();
        urlConnection.getContentType();
        urlConnection.connect();




    }

    /*
     *  调用 url.openConnection() 时，实际上并没有立即建立网络连接。它只是创建了一个 URLConnection 对象，并准备好连接所需的参数，但真正的网络请求还没有发生
     * 真正的连接是在以下时机建立的:
     * 1. 调用 connection.connect() 显式建立连接 2. 调用 connection.getInputStream() 隐式建立连接 3. 调用 url.openStream() 隐式建立连接
     *
     * 为什么需要 connect() 方法
     * 1.在连接前进行配置, 如果连接在 openConnection() 时就立即建立，这些配置就来不及设置了！
     * 2.只需要头部信息，不需要响应体
     *
     *
     *
     * */

    public static void connectMethod()  throws Exception{

        URL url = new URL("https://example.com/api/data");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        // 在连接之前进行各种配置
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Authorization", "Bearer token123");
        connection.setDoOutput(true); // 准备写入请求体
        connection.setConnectTimeout(5000); // 设置连接超时
        connection.setReadTimeout(10000);   // 设置读取超时

        // 现在才真正建立连接
        connection.connect();

        // 写入请求体
        try (OutputStream os = connection.getOutputStream()) {
            String jsonInput = "{\"name\":\"John\", \"age\":30}";
            os.write(jsonInput.getBytes());
            os.flush();
        }

        // 读取响应
        int responseCode = connection.getResponseCode();
    }

    public static void getInfo() throws Exception{
        URL url = new URL("https://example.com/large-file.zip");
        URLConnection connection = url.openConnection();

        // 只建立连接获取头部信息，不获取内容
        connection.connect();

        long fileSize = connection.getContentLengthLong();
        long lastModified = connection.getLastModified();
        String contentType = connection.getContentType();

        System.out.println("文件大小: " + fileSize + " bytes");
        System.out.println("最后修改: " + new Date(lastModified));
        System.out.println("内容类型: " + contentType);

        // 不需要调用 getInputStream()，节省带宽！
    }
}
