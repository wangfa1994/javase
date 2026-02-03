package com.wf.a15输入输出.a09nio;


import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;

/*
* CharSet中的方法，简便使用
* */
public class CharsetMethodTest {
    public static void main(String[] args) {

        Charset charset = Charset.forName("UTF8");
        String content = "hello word 你好";
        ByteBuffer encode = charset.encode(content);
        System.out.println("使用charset.encode编码得到字节序列");
        for (int i = 0; i < encode.limit(); i++) { // 为什么要使用limit 而不是capacity 和 CharsetTest测试类做对比 .只读取实际编码的字节
            System.out.print(encode.get(i) + " ");
        }
        System.out.print("\n使用charset.encode编码得到字符序列\t");
        CharBuffer decode = charset.decode(encode);
        System.out.print(decode);

        System.out.println("\n使用CharBuffer.wrap编码得到字符序列，在进行charset.encode编码得到字节序列");
        CharBuffer wrap = CharBuffer.wrap(content); // 使用CharBuffer进行包装
        ByteBuffer encode1 = charset.encode(wrap);
        for (int i = 0; i < encode1.limit(); i++) { // 为什么要使用limit 而不是capacity 和 CharsetTest测试类做对比 .只读取实际编码的字节
            System.out.print(encode1.get(i) + " ");
        }

        System.out.println("\n使用String的getBytes得到对应字符的字节流");
        byte[] bytes = content.getBytes(charset);
        for (int i = 0; i < bytes.length; i++) {
            System.out.print(bytes[i] + " ");
        }

    }

    /*
    *
     * CharSet中的方法，上面是CharsetEncoder 和 CharsetDecoder 的方法
     * 1. CharBuffer decode(ByteBuffer bb)：将ByteBuffer中的字节序列转换成字符序列的便捷方法
     * 2. ByteBuffer encode(CharBuffer cb)：将CharBuffer中的字符序列转换成字节序列的便捷方法
     * 3. ByteBuffer encode(String str)：将String中的字符序列转换成字节序列的便捷方法
    * */


    /*
    * 在String类里也提供了一个getBytes(String charset)方法，该方法返回byte[]，该方法也是使用指定的字符集将字符串转换成字节序列
    *
    * */
}
