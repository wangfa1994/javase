package com.wf.a18类加载机制和反射;

public class ClassLoadDemo {

    public static void main(String[] args) {
        ClassLoader systemLoader = ClassLoader.getSystemClassLoader();
        System.out.println("系统类加载器: "+systemLoader);
        ClassLoader extensionLader = systemLoader.getParent();
        System.out.println("扩展类加载器：" + extensionLader);
        System.out.println("扩展类加载器的加载路径：" + System.getProperty("java.ext.dirs"));
        System.out.println("扩展类加载器的parent: " + extensionLader.getParent());
        /* java 9 之后变了
        * */
    }
}
