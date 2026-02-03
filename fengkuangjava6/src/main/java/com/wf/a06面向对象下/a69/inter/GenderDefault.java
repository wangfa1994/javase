package com.wf.a06面向对象下.a69.inter;

public enum GenderDefault implements GenderDesc {
    // 此处的枚举值必须调用对应构造器来创建
    MALE("男"),
    FEMALE("女");


    private final String name;

    // 枚举类的构造器只能使用private修饰
    private GenderDefault(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    // 增加下面的info()方法，实现GenderDesc接口必须实现的方法
    public void info() {
        System.out.println(
                "这是一个用于用于定义性别的枚举类");
    }

    @Override
    public void info2(String s) {
        System.out.println("s");
    }
}
