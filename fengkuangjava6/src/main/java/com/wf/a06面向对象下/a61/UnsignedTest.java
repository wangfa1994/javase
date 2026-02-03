package com.wf.a06面向对象下.a61;

public class UnsignedTest {
    public static void main(String[] args)
    {
        byte b = -3;
        // 将byte类型的-3转换为无符号整数。
        System.out.println("byte类型的-3对应的无符号整数："
                           + Byte.toUnsignedInt(b)); // 输出253
        // 指定使用16进制解析无符号整数
        int val = Integer.parseUnsignedInt("ab", 16);
        System.out.println(val); // 输出171
        // 将-12转换为无符号int型，然后转换为16进制的字符串
        System.out.println(Integer.toUnsignedString(-12 , 16)); // 输出fffffff4
        // 将两个数转换为无符号整数后相除
        System.out.println(Integer.divideUnsigned(-2, 3));
        // 将两个数转换为无符号整数相除后求余
        System.out.println(Integer.remainderUnsigned(-2, 7));
    }
    /*
    * 无符号整数最大的特点是最高位不再被当成符号位，因此无符号整数不支持负数，其最小值为0。
    * 上面程序的运算结果可能不太直观。理解该程序的关键是先把操作数转换为无符号整数，然后再进行计算。
    * 以byte类型的-3为例，其原码为10000011（最高位1代表负数），其反码为11111100，补码为11111101，
    * 如果将该数当成无符号整数处理，那么最高位的1就不再是符号位，也是数值位，该数就对应为253，即上面程序的输出结果
    *
    * */
}
