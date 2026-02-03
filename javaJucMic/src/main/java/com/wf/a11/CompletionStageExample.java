package com.wf.a11;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * 咕泡学院，只为更好的你
 * 咕泡学院-Mic: 2082233439
 * http://www.gupaoedu.com
 **/
@Slf4j
public class CompletionStageExample {

    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {

        thenOne();

        CompletableFuture<Void> cf=
                CompletableFuture.supplyAsync(()->{
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    return "thenAccept message";
                }).thenAcceptAsync((result)->{

            log.info(Thread.currentThread().getName()+"第一个异步任务的返回值："+result);
        }).thenAccept(r->{
            log.info("bb"+r);
        });
        cf.get();
    }


    /**
    thenAccept thenAcceptAsync  thenAcceptAsync  这3个方法使用上一个任务的执行结果作为参数来执行当前的action。
    其中，接收的参数 是一个函数式接口Consumer，它表示一个待执行的任务，返回值是CompletionStage，表示没 有返回值
     */
    public static void thenOne(){
        CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(() -> "thenAccept message");

        CompletableFuture<Void> voidCompletableFuture = stringCompletableFuture.thenAccept(item -> {
            System.out.println("参数：" + item);
        });
        CompletableFuture<Void> voidCompletableFuture1 = voidCompletableFuture.thenAcceptAsync(item -> {
            System.out.println("参数：" + item);
        });

    }
}
