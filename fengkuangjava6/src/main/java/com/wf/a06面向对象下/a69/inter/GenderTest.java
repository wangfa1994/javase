package com.wf.a06面向对象下.a69.inter;

public class GenderTest {


    /*   枚举实现接口  */
    public static void main(String[] args) {

        GenderDefault.MALE.info();
        GenderDefault.FEMALE.info();


        Gender male = Gender.MALE;
        male.info();


    }
}
