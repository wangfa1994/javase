package com.wf.a06面向对象下.a69;

public class GenderTest {


    public static void main(String[] args) {
        // 通过Enum的valueOf()方法来获取指定枚举类的枚举值
        Gender g = Enum.valueOf(Gender.class, "FEMALE");
        // 直接为枚举值的name实例变量赋值
        g.name = "女";
        // 直接访问枚举值的name实例变量
        System.out.println(g + "代表:" + g.name);
        // 使用Gender枚举类时与使用一个普通类没有太大的差别，差别只是产生Gender对象的方式不同，
        // 枚举类的实例只能是枚举值，而不是随意地通过new来创建枚举类对象
    }


}
