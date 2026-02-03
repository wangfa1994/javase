package com.wf.a09泛型.a93.a9301;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    /*
    *            对于更广泛的泛型类来说，指定通配符上限就是为了支持类型型
                 变。比如Foo是Bar的子类，这样A<Foo>就相当于A<? extends Bar>的
                 子类，可以将A<Foo>赋值给A<? extends Bar>类型的变量，这种型变
                 方式被称为协变
    *
    * */

    public static A<Bar> getInfo1(){
        A<Bar> barA = new A<>();
        return barA;
    }

    public static A<Bar> getInfo2(){
        A<Bar> barA = new A<>();
        return barA;
    }


    /*
    * 对于协变的泛型而言，它只能调用泛型类型作为返回值类型的方法（编译器会将该方法返回值当成通配符上限的类型）；
    * 而不能调用泛型类型作为参数的方法。口诀是：协变只出不进！
    * */
    public static A<? extends Bar> getInfo3(){
        A<Foo> fooA = new A<>();
        return fooA;
    }


    /* 逆变 ,通配符的下限 ================================================= */

    public static void getInfo3(A<? super Foo> a){
    }

    public static void main(String[] args) {
        A<Bar> barA = new A<>();
        getInfo3(barA); //
        A<Object> objectA = new A<>();
        getInfo3(objectA); //

        List<A<? super Foo> > list = new ArrayList<>();
        list.add(barA); // 协变可以进行加入数据
        list.add(objectA);


        Object a = list.get(0);
    }




}
