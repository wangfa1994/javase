package com.wf.a07.forkjoin;

import java.util.concurrent.RecursiveTask;

public class CalculationTask extends RecursiveTask<Integer> {

    private Integer begin; // 子任务分割范围开始
    private Integer end; // 子任务分割范围结束

    private Integer taskCount; // 每个任务的计算大小 可以直接默认
    private Integer defaultTaskCount =400;

    public CalculationTask(Integer begin, Integer end,Integer taskCount) {
        this.begin = begin;
        this.end = end;
        this.taskCount = taskCount;
    }

    // 子任务逻辑
    @Override
    protected Integer compute() {
        if(end-begin<taskCount){
            // 表示任务不需要再拆分了，可以进行计算了
            System.out.println("开始进行计算的部分为："+begin+"--"+end);
            Integer total =0;
            for (int i=begin ;i<end;i++){
                total+=i;
            }
            return total;
        }else {
            // 表示范围太大，继续进行拆分
            CalculationTask calculationTask1 = new CalculationTask(begin,(begin+end)/2,taskCount);
            calculationTask1.fork();

            CalculationTask calculationTask2 = new CalculationTask((begin+end)/2,end,taskCount);
            calculationTask2.fork();

            return calculationTask1.join()+calculationTask2.join();
        }

    }
}
