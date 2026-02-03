package com.wf.a08集合.maps;

import java.util.EnumMap;

enum Season {
    SPRING, SUMMER, FALL, WINTER
}

public class EnumMapTest {
    public static void main(String[] args) {
        // 创建EnumMap对象，该EnumMap的所有key都是Season枚举类的枚举值
        EnumMap enumMap = new EnumMap(Season.class);
        enumMap.put(Season.SPRING, "春暖花开");
        enumMap.put(Season.SUMMER, "夏日炎炎");
        System.out.println(enumMap);
    }

    /**
     * EnumMap是一个与枚举类一起使用的Map实现，EnumMap中的所有key都必须是单个枚举类的枚举值。创建EnumMap时必须显式或隐式指定它对应的枚举类。EnumMap具有如下特征
     * 1. EnumMap在内部以数组形式保存，这种实现形式非常紧凑、高效
     * 2. EnumMap根据key的自然顺序，枚举值在枚举类中的定义顺序来维护key-value对的顺序。
     * 3. EnumMap不允许使用null作为key，但允许使用null作为value
     * 创建EnumMap时必须指定一个枚举类，从而将该EnumMap和指定枚举类关联起来
     *
    * */


}
