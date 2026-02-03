package com.wf.a18类加载机制和反射.a05.dynaProxy;

import java.lang.reflect.Proxy;

public class MyProxyFactory {


    // 为指定target生成动态代理对象
    public static Object getProxy(Object target)
            throws Exception
    {
        // 创建一个MyInvocationHandler对象
        MyInvocationHandler handler =
                new MyInvocationHandler();
        // 为MyInvocationHandler设置target对象
        handler.setTarget(target);
        // 创建、并返回一个动态代理
        return Proxy.newProxyInstance(target.getClass().getClassLoader(), target.getClass().getInterfaces() , handler);
    }
}
