package com.wf.a06面向对象下.a610;

public class InstanceOfTest {

    public void test(Bar b){

        if (b instanceof Foo ){  // 这个为什么可以进行判断， instanceof 运算符要求前面的变量要么于后面的类型具有父子关系，要么是后面类型的实例，否则编译出错

            // 你忍不住 Bar的子类可以实现Foo 接口啊。这样的话，不就可以成立了吗
        }

    }

    public static void main(String[] args) {

    }

}

interface Foo {

}
 class Bar{ // 添加final 没有子类 就会报错

}
