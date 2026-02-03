package com.wf.a03数据类型和运算符;

public class Main {

    public static void main(String[] args) {

        showString();


        underscoreTest();
//        floatTest();
        //charTest();
        //integerValTest();
    }

    private static void showString() {
        String oldStr = "my" +
                        "name" +
                        "is";

        String newStr = """
                {
                "zhangsan":"lisi"
                }
                """; // 17新特性 """符号
        System.out.println(oldStr);
        System.out.println(newStr);
    }

    public static void integerValTest() {

        int v2 = 0b01101001;  // 定义的是8位的二进制整数，但是该数值默认是32位的
        System.out.println(v2);
        int v3 = 0b00000000000000000000000001101001;
        System.out.println(v3);
        int v4 = 0b10000000000000000000000001101001;
        System.out.println(v4);
        // 计算机存储都是以补码的形式存储二进制，正数的补码与原码相同，负数的补码则需要原码取反+1，所以要得到负数的原码，则需要补码-1，取反，再转换成十进制
        //0b10000000000000000000000001101001----> 0b10000000000000000000000001101000 ---->0b11111111111111111111111110010111(原码)
        int v5 = 0b01111111111111111111111110010111;
        System.out.println(v5);

        byte v1 = (byte) 0B11101001; //定义的是8位的二进制整数，但是该数值默认是32位的,强制转换成byte则导致了溢出，导致变成负数了
        System.out.println(v1);

        //
        long v6 = 0b10000000000000000000000001101001L; // 添加了L,变成了占位64位，所以此时第32位不是符号位了
        System.out.println(v6);
    }

    public static void charTest() {
        // 直接指定单个字符作为字符值
        char aChar = 'a';
        // 使用转义字符来作为字符值
        char enterChar = '\r';
        // 使用Unicode编码值来指定字符值
        char ch = '\u9999';
        // 将输出一个'香'字符
        System.out.println(ch);
        // 定义一个'疯'字符值
        char zhong = '疯';
        // 直接将一个char变量当成int类型变量使用
        int zhongValue = zhong;
        System.out.println(zhongValue);
        // 直接把一个0～65535范围内的int整数赋给一个char变量
        char c = 97;
        System.out.println(c);
    }

    public static void floatTest() {
        float af = 5.2345556f;
        // 下面将看到af的值已经发生了改变
        System.out.println(af);
        double a = 0.0;
        double c = Double.NEGATIVE_INFINITY;
        float d = Float.NEGATIVE_INFINITY;
        // 看到float和double的负无穷大是相等的。
        System.out.println(c == d);
        // 0.0除以0.0将出现非数
        System.out.println(a / a);
        // 两个非数之间是不相等的
        System.out.println(a / a == Float.NaN);
        // 所有正无穷大都是相等的
        System.out.println(6.0 / 0 == 555.0 / 0);
        // 负数除以0.0得到负无穷大
        System.out.println(-8 / a);
        // 下面代码将抛出除以0的异常
        System.out.println(0 / 0);
    }

    public static void underscoreTest() {
        // 定义一个32位的二进制数,最高位是符号位。
        int binVal = 0B1000_0000_0000_0000_0000_0000_0000_0011;
        double pi = 3.14_15_92_65_36;
        System.out.println(binVal);
        System.out.println(pi);
        double height = 8_8_4_8.23;
        System.out.println(height);
    }


    public static void narrowConversion() {
        int iValue = 233;
        // 强制把一个int类型的值转换为byte类型的值
        byte bValue = (byte) iValue;
        // 将输出-23
        System.out.println(bValue);
        double dValue = 3.98;
        // 强制把一个double类型的值转换为int ,直接截断小数部分
        int tol = (int) dValue;
        // 将输出3
        System.out.println(tol);
    }


    public static void randomStr() {
        String result = "";
        for (int i = 0; i < 6; i++) {
            int intVal = (int) (Math.random() * 26 + 97);
            result = result + (char) intVal;
        }
        System.out.println(result);

    }

    public static void bitOperator() {
        System.out.println(5 & 9); // 将输出1
        System.out.println(5 | 9); // 将输出13
        System.out.println(~-5); // 将输出4
        System.out.println(5 ^ 9); // 将输出12
        System.out.println(5 << 2); // 输出20
        System.out.println(-5 << 2); // 输出-20
        System.out.println(-5 >> 2); // 输出-2
        System.out.println(-5 >>> 2); // 输出1073741822


        /*
        *  5 : 00000101
        *  9 : 00001001
        * -5 : 原码10000000000000000000000000000101  反码11111111111111111111111111111010 加1 11111111111111111111111111111011 这个才是计算机存储的补码
        * & 都为1才是1    ===>00000001 ---->1
        * | 有一个1就1    ===>00001101 -----> 8+4+1=13
        * 非 全部取反     ===>00000000000000000000000000000100 ----->4
        * 异或 相同返回0，不同返回1 ===> 00001100 -----> 8+4=12
        * 左移 所有位置向左移动，符号位不变  ===> 00010100 ----->16+4=20
        * -5 ===> 11111111111111111111111111111011  补码左移 11111111111111111111111111101100 减1  11111111111111111111111111101100-0000000000000000000000000000001 取反的 1000000000000000000000000000010111
        * -5 ===> 111111111111111111111111111111011 减1得反码 111111111111111111111111111111010 取反的原码  10000000000000000000000000000101 左移的值 10000000000000000000000000010100---->-20
        * 右移 所有位置向右移动，
        * 无符号右移 ，符号位
        *
        *
        *
        *
        *
        * */
    }


}
