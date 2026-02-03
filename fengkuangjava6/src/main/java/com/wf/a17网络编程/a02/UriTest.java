package com.wf.a17网络编程.a02;

import java.net.URI;

public class UriTest {
        public static void main(String[] args) {

            /* 创建部分 */
            String uriString = "https://user:pass@www.example.com:8080/path/to/file?name=John%20Doe&age=30#section1";
            URI uri = URI.create(uriString);

            /*URI builtUri = new URIBuilder()
                    .setScheme("https")
                    .setHost("example.com")
                    .setPath("/api/users")
                    .setParameter("page", "1")
                    .setParameter("limit", "10")
                    .build();*/



            // 解析各个组成部分
            System.out.println("=== URI 组成部分 ===");

            // 协议相关
            System.out.println("Scheme: " + uri.getScheme());           // https 得到方案/协议

            //授权机构相关
            System.out.println("Authority: " + uri.getAuthority());     // user:pass@www.example.com:8080
            System.out.println("User Info: " + uri.getUserInfo());      // user:pass
            System.out.println("Host: " + uri.getHost());               // www.example.com
            System.out.println("Port: " + uri.getPort());               // 8080

            //路径相关
            System.out.println("Path: " + uri.getPath());               // /path/to/file
            System.out.println(uri.getRawPath());                       // 未解码的路径

            // 查询参数相关
            System.out.println("Query: " + uri.getQuery());             // name=John%20Doe&age=30
            System.out.println(uri.getRawQuery());                      // 未解码的查询字符串

            // 片段相关
            System.out.println("Fragment: " + uri.getFragment());       // section1

            // 判断和验证方法
            System.out.println("\n=== URI 属性 ===");
            System.out.println("Is Absolute: " + uri.isAbsolute());     // true 是否是绝对URI
            System.out.println("Is Opaque: " + uri.isOpaque());         // false  是否是不透明URI（如mailto:）

            // 解析示例
            System.out.println("\n=== 解析示例 解析和操作 URI 的方法 ===");
            // 解析相对路径
            URI baseUri = URI.create("https://example.com/base/");
            URI relativeUri = URI.create("subdir/file.html");
            URI resolved = baseUri.resolve(relativeUri);
            System.out.println("Resolved: " + resolved); // https://example.com/base/subdir/file.html

            //计算相对路径
            URI from = URI.create("https://example.com/base/");
            URI to = URI.create("https://example.com/base/child/file");
            URI relativized = from.relativize(to);
            System.out.println("relativize："+relativized); // child/file

            // 路径规范化
            URI withDots = URI.create("https://example.com/./a/./b/../c");
            URI normalized = withDots.normalize();
            System.out.println(normalized); // https://example.com/a/c

        }

        /*
        *
        * getScheme(), getHost(), getPort(), getPath(), getQuery(), getFragment()
        * resolve(), relativize(), normalize()
        * isAbsolute()
        *
        * */
}
