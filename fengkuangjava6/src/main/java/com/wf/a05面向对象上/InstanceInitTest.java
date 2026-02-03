package com.wf.a05面向对象上;

public class InstanceInitTest {
    // 先执行初始化块将a实例变量赋值为6,再执行将a实例变量赋值为9 按照顺序执行  ,调换位置再次进行执行，并且观察编译之后的字节码文件

    int a = 9;
    {
        a = 6;
    }
    public static void main(String[] args) {
        // 下面代码将输出9。
        System.out.println(new InstanceInitTest().a);
    }



}