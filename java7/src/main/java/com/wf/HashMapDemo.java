package com.wf;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class HashMapDemo {

    public static void main(String[] args) throws InterruptedException {



            // 'FB'和'Ea' ，'Ca'和'DB' 会产生hash冲突，放入到同一个索引下面
            Map<String,String> map = new HashMap<>(4);
            map.put("FB","1");
            map.put("Ea","2");
            map.put("Ca","3");
            map.put("DB","4"); //进行放入的时候会进行扩容
            map.put("2b","5");
            map.put("3C","6");

    }


}
