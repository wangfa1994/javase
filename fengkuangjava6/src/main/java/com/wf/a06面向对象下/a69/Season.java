package com.wf.a06面向对象下.a69;

// 没有枚举类 enum 之前的枚举类
public class Season {

    /* 使用定义变量的方式直接进行定义*/
    public static final Season SPRING = new Season("SPRING");
    public static final Season SUMMER = new Season("SUMMER");
    public static final Season FALL = new Season("FALL");
    public static final Season WINTER = new Season("WINTER");

    private String name;

    private Season(String name) {
        this.name = name;
    }
}
