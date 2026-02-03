package com.wf.a15输入输出.a09nio;

import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/*
*
* */
public class FileLockTest {
    public static void main(String[] args) throws Exception {
        try (
                // 使用FileOutputStream获取FileChannel
                FileChannel channel = new FileOutputStream("./fengkuangjava6/fileLock.txt").getChannel();
        ) {

            // channel.lock(); // 如果没有获取到锁，阻塞等待

            // 使用非阻塞式方式对指定文件加锁
            FileLock lock = channel.tryLock();
            System.out.println("是否获取到了锁："+lock); // 如果由于另一个程序持有重叠锁而无法获取锁，则为 null,多次执行此main
            // 程序暂停60s,此时如果向文件中写入数据会提示：Cannot save D:\projectwm\javase\fengkuangjava6\fileLock.txt.Unable to write data.Original content was restored from backup.
            Thread.sleep(60000);
            // 释放锁
            lock.release();
        }
    }
    /*  1. 当lock()试图锁定某个文件时，如果无法得到文件锁，程序将一直阻塞
     *  2. tryLock()是尝试锁定文件，它将直接返回而不是阻塞，如果获得了文件锁，该方法则返回该文件锁，否则将返回null
     *
     *  文件锁也是分为排他锁和共享锁的
    *
    *
    * */
}
