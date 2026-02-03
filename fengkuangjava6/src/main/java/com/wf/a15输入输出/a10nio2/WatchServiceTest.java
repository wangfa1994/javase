package com.wf.a15输入输出.a10nio2;

import java.nio.file.*;

public class WatchServiceTest {

    public static void main(String[] args)
            throws Exception {
        // 获取文件系统的WatchService对象
        WatchService watchService = FileSystems.getDefault().newWatchService();
        // 为D:盘根路径注册监听
        Paths.get("D:/").register(watchService,
                  StandardWatchEventKinds.ENTRY_CREATE
                , StandardWatchEventKinds.ENTRY_MODIFY
                , StandardWatchEventKinds.ENTRY_DELETE);
        while (true) {
            // 获取下一个文件改动事件
            WatchKey key = watchService.take();    //试图获取下一个WatchKey，如果没有发生就等待
            for (WatchEvent<?> event : key.pollEvents()) {
                System.out.println(event.context() + " 文件发生了 " + event.kind() + "事件！");
            }
            // 重设WatchKey
            boolean valid = key.reset();
            // 如果重设失败，退出监听
            if (!valid) {
                break;
            }
        }
    }
}
