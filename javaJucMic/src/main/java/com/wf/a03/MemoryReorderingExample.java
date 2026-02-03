package com.wf.a03;

/**
 * 指令重排造成的可见性问题，
 *
 * 定义四个int类型的变量，初始化都为0。定义两个线程t1、t2，t1线程修改a和x的值，t2线程修改b和y的值，分别启动两个线程
 * 正常情况下，x和y的值，会根据t1和t2线程的执行情况来决定
 * 如果t1线程优先执行，那么得到的结果是x=0、y=1
 * 如果t2线程优先执行，那么得到的结果是x=1、y=0。
 * 如果t1和t2线程同时执行，那么得到的结果是x=1、y=1
 *
 * 运行之后会得到  0 和 0 的情况
 * **/
public class MemoryReorderingExample {
    private static int x=0,y=0;
    private static int a=0,b=0;
    public static void main(String[] args) throws InterruptedException {
        int i=0;
        while(true){
            i++;
            x=0;y=0;
            a=0;b=0;
            Thread t1=new Thread(()->{
                a=1;
                x=b;
            });
            Thread t2=new Thread(()->{
                b=1;
                y=a;
            });
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            if(x==0&&y==0){
                String result="第"+i+"次("+x+","+y+")";
                System.out.println(result);
                break;
            }
        }
    }
}
