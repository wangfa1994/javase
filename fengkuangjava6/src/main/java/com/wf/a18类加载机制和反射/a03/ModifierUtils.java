package com.wf.a18类加载机制和反射.a03;

import java.lang.reflect.*;
import java.util.*;

public class ModifierUtils {

    /**
     * 检查成员是否具有指定的所有修饰符
     */
    public static boolean hasAllModifiers(Member member, int... expectedModifiers) {
        int actualModifiers = member.getModifiers();
        for (int expected : expectedModifiers) {
            if ((actualModifiers & expected) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 获取成员的可读修饰符描述
     */
    public static String getReadableModifiers(Member member) {
        String modifiers = Modifier.toString(member.getModifiers());
        return modifiers.isEmpty() ? "package-private" : modifiers;
    }

    /**
     * 过滤具有特定修饰符的方法
     */
    public static List<Method> getMethodsWithModifiers(Class<?> clazz, int requiredModifiers) {
        return Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> (method.getModifiers() & requiredModifiers) == requiredModifiers)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    // JDK 20+ 的工具方法
    /**
     * 使用 accessFlags 检查是否包含所有指定标志
     */
    public static boolean hasAllAccessFlags(Member member, AccessFlag... flags) {
        Set<AccessFlag> actualFlags = member.accessFlags();
        return Arrays.stream(flags).allMatch(actualFlags::contains);
    }

    /**
     * 比较新旧两种方式的结果是否一致
     */
    public static void compareModifierApproaches(Member member) {
        String traditional = Modifier.toString(member.getModifiers());
        String newApproach = member.accessFlags().toString();

        System.out.println("传统方式: " + traditional);
        System.out.println("新方式: " + newApproach);
        System.out.println("是否一致: " +
                           traditional.replace(" ", "").equals(newApproach.replaceAll("[\\[\\], ]", "")));
    }
}
