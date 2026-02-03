package com.wf.a05面向对象上;

public class Son extends Person{



    //@Override
    public static String say(){
        Person.say(); //这个不算方法的重写
        return "son";
    }


    public String say1(){

        return "say1";
    }

    public String say2(){

        return "say1";
    }
}
