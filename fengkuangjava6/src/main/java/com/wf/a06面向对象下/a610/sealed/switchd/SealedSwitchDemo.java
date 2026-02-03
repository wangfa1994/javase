package com.wf.a06面向对象下.a610.sealed.switchd;

public class SealedSwitchDemo {

    public static void test(Shape shape){

        switch (shape){
            // 使用case 可以覆盖所有可能的shape类型及其后代类，所以可以不需要default分钟
            case Rectangle rectangle ->rectangle.area();
            case Triangle triangle -> triangle.info();
            case Shape shape1-> System.out.println("通用的的shape1");
        }

    }
}



sealed class Shape permits Triangle,Rectangle{

}

final class Triangle extends Shape{
    public void info(){
        System.out.println("三角形");
    }
}

final class Rectangle extends Shape{
    public void area(){
        System.out.println("面积等于长乘以宽");
    }
}

