package com.wf.a06面向对象下.a62;

public class EqualTest {
    public static void main(String[] args) {
        int it = 65;
        float fl = 65.0f;
        char ch = 'A'; //基本类型他们三个是相同的
        // 将输出true
        System.out.println("65和65.0f是否相等？" + (it == fl));
        // 将输出true
        System.out.println("65和'A'是否相等？" + (it == ch));
        System.out.println(" 65.0f和'A'是否相等？" + (fl == ch));
        String str1 = new String("hello");
        String str2 = new String("hello");
        // 将输出false
        System.out.println("str1和str2是否相等？"
                           + (str1 == str2));
        // 将输出true
        System.out.println("str1是否equals str2？"
                           + (str1.equals(str2)));
        // 由于java.lang.String与EqualTest类没有继承关系，
        // 所以下面语句导致编译错误
//		System.out.println("hello" == new EqualTest());
    }
}
