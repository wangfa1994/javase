package com.wf.a15输入输出.a09nio;


import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/*
 *
 * RandomAccessFile返回的FileChannel()是只读的还是读写的，则取决于RandomAccessFile打开文件的模式
 *
 * */
public class RandomFileChannelTest {

    public static void main(String[] args)
            throws IOException {
        File f = new File("./fengkuangjava6/src/main/java/com/wf/a15输入输出/a09nio/FileChannelTest.txt");
        try (
                // 创建一个RandomAccessFile对象
                RandomAccessFile raf = new RandomAccessFile(f, "rw");
                // 获取RandomAccessFile对应的Channel
                FileChannel randomChannel = raf.getChannel()
        ) {
            // 将Channel中所有数据映射成ByteBuffer , 即使指定了读写模式，如果将RandomAccessFile的模式改为r,也是无法写入数据的
            ByteBuffer buffer = randomChannel.map(FileChannel.MapMode.READ_WRITE, 0, f.length());
            // 把Channel的记录指针移动到最后
            randomChannel.position(f.length());
            // 将buffer中所有数据输出
            randomChannel.write(buffer);
        }
    }
}
