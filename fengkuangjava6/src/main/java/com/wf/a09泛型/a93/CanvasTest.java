package com.wf.a09泛型.a93;

import java.util.ArrayList;
import java.util.List;


/*
*  Shape是一个抽象父类，该抽象父类有两个子类：Circle和Rectangle。接下来定义一个Canvas类，
* 该画布类可以画数量不等的形状（Shape子类的对象），那应该如何定义这个Canvas类呢
* */
public class CanvasTest {

    //同时在画布上绘制多个形状
	public void drawAll0(List<Shape> shapes)
	{
		for (Shape s : shapes)
		{
			s.draw(this);
		}
	}

    // 同时在画布上绘制多个形状，使用被限制的泛型通配符
    public void drawAll(List<? extends Shape> shapes) {
        for (Shape s : shapes) {
            s.draw(this);
        }
    }

    public static void main(String[] args) {
        List<Circle> circleList = new ArrayList<>();
        CanvasTest c = new CanvasTest();
        // 由于List<Circle>并不是List<Shape>的子类型,所以下面代码引发编译错误
        //c.drawAll0(circleList);

        c.drawAll(circleList);
    }


    public void add(List<? extends Shape> shapes) {
        //shapes.add(0,"1");
        //shapes.add(1,new Circle());
    }
}
