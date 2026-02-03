package com.wf.a16多线程.a01;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

// 使用Callable和Future创建线程
public class ThirdThread {
    public static void main(String[] args) throws ExecutionException, InterruptedException {


        callable();


        // 创建Callable对象
        ThirdThread rt = new ThirdThread();
        // 先使用Lambda表达式创建Callable<Integer>对象
        // 使用FutureTask来包装Callable对象
        FutureTask<Integer> task = new FutureTask<Integer>((Callable<Integer>) () -> {
            int i = 0;
            for (; i < 100; i++) {
                System.out.println(Thread.currentThread().getName() + " 的循环变量i的值：" + i);
            }
            // call()方法可以有返回值
            System.out.println("返回最终的结果"+i);
            return i;
        });
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + " 的循环变量i的值：" + i);
            if (i == 20) {
                // 实质还是以Callable对象来创建、并启动线程
                new Thread(task, "有返回值的线程").start();
            }
        }
        try {
            // 获取线程返回值
            System.out.println("子线程的返回值：" + task.get());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void callable() throws ExecutionException, InterruptedException {

        // 1. 创建一个带返回值的线程执行流程
        Callable<Integer> callable = new Callable<>() {

            @Override
            public Integer call() throws Exception {
                int i = 0;
                for (; i < 100; i++) {
                    System.out.println(Thread.currentThread().getName() + " 的循环变量i的值：" + i);
                }
                // call()方法可以有返回值
                System.out.println("返回最终的结果"+i);
                return i;
            }
        };

        // 2. 将callable与FutureTask进行绑定
        FutureTask<Integer> integerFutureTask = new FutureTask<>(callable);

        // 3. 将futureTask 通过线程类进行执行
        Thread thread = new Thread(integerFutureTask);
        thread.start();

        // 通过FutureTask得到线程的结果
        Integer integer = integerFutureTask.get();
        System.out.println("子线程的返回值：" + integer);
    }
    /**
     * 通过实现Runnable接口创建多线程时，Thread类的作用就是把run()方法包装成线程执行体。那么是否可以直接把任意方法都包装成线程执行体呢。
     * 最初是不行的，不过C#可以把任意方法包装成线程执行体，包括有返回值的方法
     * 也许受此启发，从Java 5开始，Java提供了Callable接口，Callable接口提供了一个call()方法可以作为线程执行体，
     * 但call()方法比run()方法功能更强大。可以新增返回值和抛出异常。
     * 因此完全可以提供一个Callable对象作为Thread的target，线程的线程执行体就是该Callable对象的call()方法。
     * 但是。Callable接口是Java 5新增的接口，而且它不是Runnable接口的子接口，
     * 所以Callable对象不能直接作为Thread的target。
     * 而且call()方法还有一个返回值——call()方法并不是直接调用，它是作为线程执行体被调用的。那么如何获取call()方法的返回值呢
     * Java 5提供了Future接口来代表Callable接口里call()方法的返回值，并为Future接口提供了一个FutureTask实现类，
     * 该实现类实现了Future接口，并实现了Runnable接口——可以作为Thread类的target。
     * 通过Future接口可以得到结果，并且可以作为Thread的target
     *
     *
     */
}
