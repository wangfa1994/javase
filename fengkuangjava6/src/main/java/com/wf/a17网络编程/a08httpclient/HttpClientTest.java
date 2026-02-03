package com.wf.a17网络编程.a08httpclient;

import java.io.IOException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class HttpClientTest {

    public static void main(String[] args) throws Exception {

        //asyncRequest();
        System.out.println("===============================");
        //getRequest();
        System.out.println("===============================");
        postRequest();
    }


    public static void getRequest() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://httpbin.org/get")).build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println("Body: " + response.body());
    }


    public static  void getRequestDetail() throws IOException, InterruptedException {
        // 1. 创建httpClient对象
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(200))
                //.proxy(ProxySelector.of(new InetSocketAddress("proxy.crayit.com",80)))
                .build();

        // 2. 创建httpRequest对象
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:8080/for/secret.jsp"))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type","text/html")
                .GET()
                .build();

        // 3. 设定将服务器返回的响应转换成具体数据类型
        HttpResponse.BodyHandler<String> bh = HttpResponse.BodyHandlers.ofString();

        // 4. 发送请求，获得服务器相应
        HttpResponse<String> response = client.send(request, bh);
        System.out.println("响应码: "+response.statusCode());
        System.out.println("响应头："+response.headers());
        System.out.println("响应体："+response.body());

    }

    public static void postRequest() throws InterruptedException {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        //
        String json = "{\"name\":\"Qwen\",\"language\":\"Java\"}";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/post"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        //
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println);
                //.join(); // 等待完成
        System.out.println("jieshula");
        Thread.sleep(10000);
    }

    public static void postRequestDetail() throws IOException, InterruptedException {
        // 为HttpClient设置了默认的Cookie处理器，这样该HttpClient对象才能维护与服务器端的Session状态，Web应用的登录状态一般保存在Session中
        CookieHandler.setDefault(new CookieManager());
        // 1. 创建httpClient对象
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(200))
                //.proxy(ProxySelector.of(new InetSocketAddress("proxy.crayit.com",80)))
                .cookieHandler(CookieHandler.getDefault())
                .build();

        // 2. 创建httpRequest对象
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:8080/for/secret.jsp"))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type","application/x-www-form-urlencoded") // 指定以提交表单的方式编码请求体
                .POST(HttpRequest.BodyPublishers.ofString("name=zhangsan&pass=mima"))
                .build();

        // 3. 发送请求,指定返回类型
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("响应码: "+response.statusCode());
        System.out.println("响应头："+response.headers());
        System.out.println("响应体："+response.body());
    }

    // 发送异步请求 只要发送网络请求，就有可能存在网络延迟、等待服务器响应等时间开销。
    // 如果调用send()方法发送同步请求，在服务器响应到来之前，该方法不能返回，当前线程也会在该send()方法处阻塞—这就是同步请求的缺点；
    // 如果调用sendAsync()方法发送异步请求，该方法不会阻塞当前线程，程序执行了sendAsync()方法后会立即向下执行。
    // 程序使用sendAsync()方法发送请求后，该方法会立即返回一个CompletableFuture对象，它代表一个将要完成的任务—但具体何时完成，不确定。
    // 因此，程序要为CompletableFuture设置消费监听器，当CompletableFuture代表的任务完成时，该监听器就会被激发


    public static void asyncRequest() throws InterruptedException {

        CookieHandler.setDefault(new CookieManager());
        // 1. 创建httpClient对象
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(200))
                //.proxy(ProxySelector.of(new InetSocketAddress("proxy.crayit.com",80)))
                .cookieHandler(CookieHandler.getDefault())
                .build();

        // 2. 创建httpRequest对象
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:8080/for/secret.jsp"))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type","application/x-www-form-urlencoded") // 指定以提交表单的方式编码请求体
                .POST(HttpRequest.BodyPublishers.ofString("name=zhangsan&pass=mima"))
                .build();

        // 3. 发送异步请求，返回CompletableFuture
        CompletableFuture<HttpResponse<String>> httpResponseCompletableFuture =
                client.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        //  CompletableFuture 代表的异步完成之后开始进行处理
        httpResponseCompletableFuture.
                thenApply(resp-> new Object[]{resp.statusCode(),resp.body()}) // 对返回值进行转换
                .thenAccept(result->{  // 对返回值进行处理
                    System.out.println("响应码: "+result[0]);
                    System.out.println("响应体："+result[1]);
                });

        // 4. 也可以直接进行处理返回值而不进行转换
        httpResponseCompletableFuture
                .thenAccept(response->{  // 对返回值进行处理
                    System.out.println("响应码: "+response.statusCode());
                    System.out.println("响应头："+response.headers());
                    System.out.println("响应体："+response.body());
                });

        System.out.println("over============");
        Thread.sleep(10000);// 等待异步结果
    }
}
