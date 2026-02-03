package com.wf.a14注解;

@MyTag(name = "zhangsan", age = 15)
public class MyTagTest {
    public static void main(String[] args) {
        Class<MyTag> myTagClass = MyTag.class;
        Class<?>[] interfaces = myTagClass.getInterfaces();
        for (Class<?> anInterface : interfaces) {
            System.out.println(anInterface.getName());
        }


    }
}
