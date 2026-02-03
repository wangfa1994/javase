package com.wf.a18类加载机制和反射.a03;

import java.lang.reflect.AccessFlag;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Set;

/*
 *
 * 获取相关修饰符的 类
 *
 * jdk20之前 需要使用  getModifiers方法配合  Modifier
 * jdk20之后使用 accessFlags方法和AccessFlag枚举
 *
 * 他们都是来自于member接口的定义哦
 * */
public class ModifierTest {

    public static void main(String[] args) throws Exception {
        getClassFlag();
        System.out.println("=============");
        getMethodFlag();
        System.out.println("=============");
        getFiledFlag();
    }


    /*获取类的修饰符*/
    public static void getClassFlag() {
        Class<?> clazz = String.class;

        // 方式1: 使用 getModifiers() 和 Modifier 类
        int modifiers = clazz.getModifiers();
        System.out.println("Class modifiers (int): " + modifiers);
        System.out.println("Class modifiers (string): " + Modifier.toString(modifiers));

        // 方式2: 使用 accessFlags() (JDK 20+)
        Set<AccessFlag> flags = clazz.accessFlags();
        System.out.println("Class access flags: " + flags);

        // 使用 Modifier 类的静态方法检查
        System.out.println("Is public? " + Modifier.isPublic(modifiers));
        System.out.println("Is final? " + Modifier.isFinal(modifiers));
    }

    /*获取方法的修饰符 */
    public static void getMethodFlag() throws NoSuchMethodException {
        Method method = String.class.getMethod("length");

// 方式1: 使用 getModifiers()
        int modifiers = method.getModifiers();
        System.out.println("Method modifiers (int): " + modifiers);
        System.out.println("Method modifiers (string): " + Modifier.toString(modifiers));

// 方式2: 使用 accessFlags() (JDK 20+)
        Set<AccessFlag> flags = method.accessFlags();
        System.out.println("Method access flags: " + flags);

// 使用 Modifier 类的静态方法检查
        System.out.println("Is public? " + Modifier.isPublic(modifiers));
        System.out.println("Is abstract? " + Modifier.isAbstract(modifiers));
    }

    /* 获取字段的修饰符 */
    public static void getFiledFlag() throws NoSuchFieldException {

        Field field = String.class.getDeclaredField("value");

// 方式1: 使用 getModifiers()
        int modifiers = field.getModifiers();
        System.out.println("Field modifiers (int): " + modifiers);
        System.out.println("Field modifiers (string): " + Modifier.toString(modifiers));

// 方式2: 使用 accessFlags() (JDK 20+)
        Set<AccessFlag> flags = field.accessFlags();
        System.out.println("Field access flags: " + flags);

// 使用 Modifier 类的静态方法检查
        System.out.println("Is private? " + Modifier.isPrivate(modifiers));
        System.out.println("Is final? " + Modifier.isFinal(modifiers));
    }

}
