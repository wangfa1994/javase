package com.wf.a09泛型.sikao;

public class DemoTest {


    public static void main(String[] args) {

        Container<Student> container = new Container(new Teacher());

       // Container<Student> containerT = new Container<>(new Teacher());


        //ContainerChar<StringBuffer> stringBufferContainerChar = new ContainerChar<>("hello");

        /* 这种是不规范的写法，编译器无法进行完整的校验，只能控制上界限，应该添加对应的<>  传递String不是StringBuff */
        ContainerChar<StringBuffer> stringBufferContainerCharA = new ContainerChar("hello"); // 这里会当做Object进行处理

        // 这种不规范的写法能执行，但是是错误的
        System.out.println(stringBufferContainerCharA.getData());
        // 运行时时候都会当做Object进行处理

       // stringBufferContainerCharA.setData("ss"); // 这里只能使用StringBuffer
    }
}
