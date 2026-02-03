package com.wf.a18类加载机制和反射.a05.dynaProxy.cat;

public class SmallCat implements Cat{
    @Override
    public void catInfo() {
        System.out.println("我是一只小猫");
    }

    @Override
    public void catRun() {
        System.out.println("我奔跑超级迅速");

    }
}
