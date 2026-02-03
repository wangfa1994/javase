package com.wf.a17网络编程.a02;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/*
 *  使用URLDecoder和URLEncoder 完成普通字符串和application/x-www-form-urlencoded MIME字符串之间的相互转换
 *
 *  application/x-www-form-urlencoded MIME字符串 指的是url中被编码的字符串，变成类似乱码的%E7%96%AF%E7%8B%82字符串
 *
 *
 * 当URL地址里包含非西欧字符的字符串时，系统会将这些非西欧字符串转换成application/x-www-form-urlencoded MIME字符串 。
 * 编程过程中可能涉及普通字符串和这种特殊字符串的相关转换，这就需要使用URLDecoder和URLEncoder类
 *
 *
 *
 * */
public class URLDecoderTest {

    public static void main(String[] args)
            throws Exception {
        // 将application/x-www-form-urlencoded字符串转换成普通字符串
        // 其中的字符串直接从图17.3所示窗口复制过来
        String keyWord = URLDecoder.decode("%E7%96%AF%E7%8B%82java", StandardCharsets.UTF_8);
        System.out.println(keyWord);
        // 将普通字符串转换成
        // application/x-www-form-urlencoded字符串
        String urlStr = URLEncoder.encode("疯狂Android讲义", StandardCharsets.UTF_8);
        System.out.println(urlStr);
        String urlDecode = URLDecoder.decode(urlStr, StandardCharsets.UTF_8);
        System.out.println(urlDecode);
    }

    /*
    * 仅包含西欧字符的普通字符串和application/x-www-form-urlencoded MIME字符串无须转换，
    * 包含中文字符的普通字符串则需要转换，转换方法是每个中文字符占两个字节，每个字节可以转换成两个十六进制的数字，
    * 所以每个中文字符将转换成“%XX%XX”的形式。
    * 采用不同的字符集时，每个中文字符对应的字节数并不完全相同，所以使用URLEncoder和URLDecoder进行转换时也需要指定字符集
    *
    * */
}
