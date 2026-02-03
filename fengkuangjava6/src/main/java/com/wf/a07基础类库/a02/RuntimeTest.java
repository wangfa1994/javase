package com.wf.a07基础类库.a02;

import java.io.IOException;

public class RuntimeTest {

    public static void main(String[] args) throws IOException {
        // 获取Java程序关联的运行时对象
        Runtime rt = Runtime.getRuntime();
        System.out.println("处理器数量："
                           + rt.availableProcessors());
        System.out.println("JVM空闲内存数："
                           + rt.freeMemory());
        System.out.println("JVM总内存数："
                           + rt.totalMemory());
        System.out.println("JVM可用最大内存数：" + rt.maxMemory());



        // 运行记事本程序
        rt.exec("notepad.exe"); // 启动另外的程序
    }
}
