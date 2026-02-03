package com.wf.a18类加载机制和反射.a05.dynaProxy;

public class GunDog implements Dog {
    // 实现info()方法，仅仅打印一个字符串
    public void info() {
        System.out.println("我是一只猎狗");
    }

    // 实现run()方法，仅仅打印一个字符串
    public void run() {
        System.out.println("我奔跑迅速");
    }
}


