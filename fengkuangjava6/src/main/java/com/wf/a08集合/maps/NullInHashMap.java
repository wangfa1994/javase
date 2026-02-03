package com.wf.a08集合.maps;

import java.util.HashMap;

/*
* HashMap里最多只有一个key-value对的key为null，但可以有无数多个key-value对的value为null
* */
public class NullInHashMap {

    public static void main(String[] args) {
        HashMap hm = new HashMap();
        // 试图将两个key为null的key-value对放入HashMap中
        hm.put(null, null);
        hm.put(null, null);
        // 将一个value为null的key-value对放入HashMap中
        hm.put("a", null);
        // 输出Map对象
        System.out.println(hm);
    }
}
