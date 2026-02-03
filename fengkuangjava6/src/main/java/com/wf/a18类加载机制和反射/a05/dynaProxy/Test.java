package com.wf.a18类加载机制和反射.a05.dynaProxy;

import com.wf.a18类加载机制和反射.a05.dynaProxy.cat.Cat;
import com.wf.a18类加载机制和反射.a05.dynaProxy.cat.SmallCat;

import java.lang.reflect.Proxy;

public class Test {

    public static void main(String[] args) throws Exception {
        // 创建一个原始的GunDog对象，作为target
        Dog target = new GunDog();
        // 以指定的target来创建动态代理
        Dog dog = (Dog) MyProxyFactory.getProxy(target);
        dog.info();
        dog.run();
        System.out.println("========== hello word ==========");

        Cat catTarget = new SmallCat();
        Cat cat = (Cat) MyProxyFactory.getProxy(catTarget);
        cat.catInfo();

        cat.catRun();
    }
}
