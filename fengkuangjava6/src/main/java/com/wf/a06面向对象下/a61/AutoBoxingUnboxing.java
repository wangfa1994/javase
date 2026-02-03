package com.wf.a06面向对象下.a61;

public class AutoBoxingUnboxing {

    public static void main(String[] args) {

        integerAutoBoxingUnboxing();

        // 直接把一个基本类型变量赋给Integer对象
        Integer inObj = 5;
        // 直接把一个boolean类型变量赋给一个Object类型的变量
        Object boolObj = true;
        // 直接把一个Integer对象赋给int类型的变量
        int it = inObj;
        if (boolObj instanceof Boolean) {
            // 先把Object对象强制类型转换为Boolean类型，再赋给boolean变量
            boolean b = (Boolean) boolObj;
            System.out.println(b);
        }
    }

    public static void  integerAutoBoxingUnboxing(){
        Integer inObj1 = 5; // 进行了自动包装，实际上调用的是Integer.valueof
        Integer inObj2 = 5;
        System.out.println(inObj1 == inObj2);


        Integer inObjb1 = 521; // 进行了自动包装，实际上调用的是Integer.valueof
        Integer inObjb2 = 521;
        System.out.println(inObjb1 == inObjb2);  // 使用 jvm参数 -XX:AutoBoxCacheMax=1000 只影响 Integer.valueOf() 方法的缓存范围，对 new Integer() 无效

        Integer inObjb11 = new Integer(521); // jdk 9之后 被抛弃了，不能使用缓存机制
        Integer inObjb22 = new Integer(521);

        System.out.println(inObjb11 == inObjb22);
    }
}
