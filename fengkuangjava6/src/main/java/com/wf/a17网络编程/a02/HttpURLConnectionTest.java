package com.wf.a17网络编程.a02;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/*
*  HttpURLConnection 是 URLConnection 的子类，专门用于处理 HTTP 和 HTTPS 协议。它提供了丰富的 API 来构建和发送 HTTP 请求，并处理响应
*
* */
public class HttpURLConnectionTest {

    /*方法介绍*/
    public static void methodInfo() throws URISyntaxException, IOException {
        URI uri = new URI("https://gips1.baidu.com/it/u=4145892829,4274953263&fm=3074&app=3074&f=PNG?w=2560&h=1440");
        URL url = uri.toURL();
        HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();

        // 1. 设置请求方法类型
        httpURLConnection.setRequestMethod("GET"); // GET  POST   PUT   DELETE    HEAD（只获取头部）


        // 2.设置请求头方法
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        // 添加多个值到同一个头部
        httpURLConnection.addRequestProperty("Accept", "text/html");
        httpURLConnection.addRequestProperty("Accept", "application/xml");

        // 认证相关
        // Basic 认证
        String auth = "username:password";
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        httpURLConnection.setRequestProperty("Authorization", "Basic " + encodedAuth);
        // Bearer Token 认证
        httpURLConnection.setRequestProperty("Authorization", "Bearer your-token-here");


        //3.连接参数配置
        // 3.1 超时设置
        httpURLConnection.setConnectTimeout(5000);    // 连接超时 5秒
        httpURLConnection.setReadTimeout(10000);      // 读取超时 10秒

        // 3.2 其他配置
        httpURLConnection.setDoOutput(true);          // 允许向服务器发送数据
        httpURLConnection.setDoInput(true);           // 允许从服务器读取数据（默认true）
        httpURLConnection.setUseCaches(false);        // 禁用缓存
        httpURLConnection.setInstanceFollowRedirects(true); // 是否自动跟随重定向




        /* ====== 如果是POST请求的话，必须设置属性 开始 ====== */
        /*
        httpURLConnection.setDoOutput(true);
        // 写入请求体
        String postData = "key1=value1&key2=value2";
        try (OutputStream os = httpURLConnection.getOutputStream()) {
            byte[] input = postData.getBytes("utf-8");
            os.write(input, 0, input.length);
        }
        */
        /* ====== 如果是POST请求的话，必须设置属性 结束 ====== */

        /*  得到响应的相关信息  */
        Map<String, List<String>> headers = httpURLConnection.getHeaderFields(); // 得到所有的响应头信息
        int responseCode = httpURLConnection.getResponseCode();
        String contentType = httpURLConnection.getHeaderField("Content-Type"); // 获取特定的响应头信息
        String contentLength = httpURLConnection.getHeaderField("Content-Length");
        String server = httpURLConnection.getHeaderField("Server");

        System.out.println(responseCode == HttpURLConnection.HTTP_OK);
        InputStream inputStream = httpURLConnection.getInputStream();

        // 获取所有响应头


    }

    /*
    *
    *
    *
    *
    *
    * */

            public static String sendGetRequest(String urlString) throws IOException {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();

                try {
                    // 配置请求
                    connection.setRequestMethod("GET");
                    connection.setRequestProperty("Accept", "application/json");
                    connection.setConnectTimeout(5000);
                    connection.setReadTimeout(10000);

                    // 获取响应码
                    int responseCode = connection.getResponseCode();
                    System.out.println("响应码: " + responseCode);

                    // 读取成功响应
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        try (BufferedReader reader = new BufferedReader(
                                new InputStreamReader(connection.getInputStream()))) {

                            StringBuilder response = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                response.append(line);
                            }
                            return response.toString();
                        }
                    } else {
                        // 读取错误响应
                        try (BufferedReader reader = new BufferedReader(
                                new InputStreamReader(connection.getErrorStream()))) {

                            StringBuilder errorResponse = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                errorResponse.append(line);
                            }
                            throw new IOException("HTTP Error: " + responseCode + " - " + errorResponse.toString());
                        }
                    }
                } finally {
                    connection.disconnect(); // 重要：总是断开连接
                }
            }

            public static void main(String[] args) {
                try {
                    String response = sendGetRequest("https://jsonplaceholder.typicode.com/posts/1");
                    System.out.println("响应内容: " + response);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

    public static String sendPostRequest(String urlString, String jsonData) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        try {
            // 配置 POST 请求
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; utf-8");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(10000);
            connection.setDoOutput(true);
            // 发送请求体
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonData.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // 获取响应
            int responseCode = connection.getResponseCode();
            System.out.println("响应码: " + responseCode);

            if (responseCode == HttpURLConnection.HTTP_CREATED ||
                responseCode == HttpURLConnection.HTTP_OK) {

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), "utf-8"))) {

                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    return response.toString();
                }
            } else {
                throw new IOException("HTTP Error: " + responseCode);
            }
        } finally {
            connection.disconnect();
        }
    }


    public static void sendPostRequest(String[] args) {
        String jsonData = "{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}";

        try {
            String response = sendPostRequest("https://jsonplaceholder.typicode.com/posts", jsonData);
            System.out.println("创建成功: " + response);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
