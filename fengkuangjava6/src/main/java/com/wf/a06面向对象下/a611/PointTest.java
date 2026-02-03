package com.wf.a06面向对象下.a611;


import java.util.Objects;

//定义一个Record类，定义了两个组件 x  和 y ,编译器会为x，y分别生成final实例变量及同名方法。
// 还会生成带两个参数的构造器用于初始化xy变量。也会生成toString，equals，hashCode方法
final record Point(int x,int y){

    // 成员变量只能是类变量
    private static String color;
    // 初始化代码块只能是类初始化块
    static {
        System.out.println("初始化块");
    }

    public void info(){
        System.out.println("point 的 info 方法 ");
    }
}
public class PointTest {

    public static void main(String[] args) {
        // 声明变量，创建对象，该构造器由编译器自动提供
        Point point = new Point(2,3);
        //调用自动生成的x方法，相当于getter方法
        System.out.println(point.x());
        System.out.println(point);
    }
}

// 编译器对应的java类
final class PointJ{

    private final  int x;
    private final  int y;

    public PointJ(int x,int y){
        this.x = x;
        this.y =y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    @Override
    public String toString() {
        return "PointJ[" +
               "x=" + x +
               ", y=" + y +
               ']';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PointJ pointJ = (PointJ) o;
        return x == pointJ.x && y == pointJ.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
