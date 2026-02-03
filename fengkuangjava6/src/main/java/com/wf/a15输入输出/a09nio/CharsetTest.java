package com.wf.a15输入输出.a09nio;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Properties;
import java.util.SortedMap;

/*
 *  Charset的使用
 *
 * */
public class CharsetTest {

    public static void main(String[] args) throws CharacterCodingException {

        Properties properties = System.getProperties();  // 访问本地系统的文件编码格式， 文件编码格式的属性名为file.encoding
        System.out.println(properties);
        System.out.println("获取Java支持的全部字符集========================");

        // 获取Java支持的全部字符集
        SortedMap<String, Charset> map = Charset.availableCharsets();
        for (String alias : map.keySet()) {
            // 输出字符集的别名和对应的Charset对象
            System.out.println(alias + "----->" + map.get(alias));
        }


        /* 一旦知道字符集的别名之后，程序就可以调用Charset的forName方法来创建对应的Charset对象， */
        Charset charset = Charset.forName("GBK");

        /*得到Charset之后，就可以得到编码器和解码器*/
        CharsetEncoder charsetEncoder = charset.newEncoder();
        CharsetDecoder charsetDecoder = charset.newDecoder();

        /* 得到对应的编码器和解码器之后，就可以调用相关方法进行处理 */
        // 创建一个CharBuffer对象
        CharBuffer cbuff = CharBuffer.allocate(8);
        cbuff.put('孙');
        cbuff.put('悟');
        cbuff.put('空');
        cbuff.flip();
        // 将CharBuffer中的字符序列转换成字节序列
        ByteBuffer bbuff = charsetEncoder.encode(cbuff);

        // 循环访问ByteBuffer中的每个字节
        for (int i = 0; i < bbuff.capacity(); i++) {
            System.out.print(bbuff.get(i) + " ");
        }

        // 将ByteBuffer的数据解码成字符序列
        System.out.println("\n" + charsetDecoder.decode(bbuff));

        /* CharBuffer 与 ByteBuffer 的转换 */



    }

    /*
    * 1. CharsetEncoder的encode()方法就可以将CharBuffer或String（字符序列）转换成ByteBuffer（字节序列）
    * 2. CharsetDecoder的decode()方法就可以将ByteBuffer（字节序列）转换成CharBuffer（字符序列）
    *
    * CharSet中的方法，上面是CharsetEncoder 和 CharsetDecoder 的方法
    * 1. CharBuffer decode(ByteBuffer bb)：将ByteBuffer中的字节序列转换成字符序列的便捷方法
    * 2. ByteBuffer encode(CharBuffer cb)：将CharBuffer中的字符序列转换成字节序列的便捷方法
    * 3. ByteBuffer encode(String str)：将String中的字符序列转换成字节序列的便捷方法
    *
    *
    *
    *
    * Java 7 新 增 了 一 个 StandardCharsets 类 ， 该类里包含了ISO_8859_1、UTF_8、UTF_16等类变量，这些类变量代表了最常用的字符集对应的Charset对象
    *
    * */
}
