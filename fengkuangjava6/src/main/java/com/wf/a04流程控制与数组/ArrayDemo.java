package com.wf.a04流程控制与数组;

import java.util.Arrays;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

public class ArrayDemo {

    public static void main(String[] args) {

        Maze3D m = new ArrayDemo().new Maze3D();
        m.three();
    }

    // 一维数组
    public static void oneArray() {
        // 定义并初始化数组，使用静态初始化
        int[] a = {5, 7, 20};
        // 定义并初始化数组，使用动态初始化
        int[] b = new int[4];
        // 输出b数组的长度
        System.out.println("b数组的长度为：" + b.length);
        // 循环输出a数组的元素
        for (int i = 0, len = a.length; i < len; i++) {
            System.out.println(a[i]);
        }
        // 循环输出b数组的元素
        for (int i = 0, len = b.length; i < len; i++) {
            System.out.println(b[i]);
        }
        // 因为a是int[]类型，b也是int[]类型，所以可以将a的值赋给b。
        // 也就是让b引用指向a引用指向的数组
        b = a;
        // 再次输出b数组的长度
        System.out.println("b数组的长度为：" + b.length);
    }

    // 二维数组
    public static void twoArrays(String[] args) {
        // 定义一个二维数组
        int[][] a;
        // 把a当成一维数组进行初始化，初始化a是一个长度为4的数组
        // a数组的数组元素又是引用类型
        a = new int[4][];
        // 把a数组当成一维数组，遍历a数组的每个数组元素
        for (int i = 0, len = a.length; i < len; i++) {
            System.out.println(a[i]);
        }
        // 初始化a数组的第一个元素
        a[0] = new int[2];
        // 访问a数组的第一个元素所指数组的第二个元素
        a[0][1] = 6;
        // a数组的第一个元素是一个一维数组，遍历这个一维数组
        for (int i = 0, len = a[0].length; i < len; i++) {
            System.out.println(a[0][i]);
        }

        // 同时初始化二维数组的2个维数
        int[][] b = new int[3][4];

        // 使用静态初始化的语法来初始化一个二维数组
        String[][] str1 = new String[][]{new String[3]
                , new String[]{"hello"}};
        // 使用简化的静态初始化语法来初始化二维数组
        String[][] str2 = {new String[3]
                , new String[]{"hello"}};
        System.out.println(str1[1][0]);
        System.out.println(str2[1][0]);
    }

 //
    public static void arraysUtil1() {
        // 定义一个a数组
        int[] a = new int[]{3, 4, 5, 6};
        // 定义一个a2数组
        int[] a2 = new int[]{3, 4, 5, 6};
        // a数组和a2数组的长度相等，每个元素依次相等，将输出true
        System.out.println("a数组和a2数组是否相等："
                           + Arrays.equals(a, a2));
        // 通过复制a数组，生成一个新的b数组
        int[] b = Arrays.copyOf(a, 6);
        System.out.println("a数组和b数组是否相等："
                           + Arrays.equals(a, b));
        // 输出b数组的元素，将输出[3, 4, 5, 6, 0, 0]
        System.out.println("b数组的元素为："
                           + Arrays.toString(b));
        // 将b数组的第3个元素（包括）到第5个元素（不包括）赋为1
        Arrays.fill(b, 2, 4, 1);
        // 输出b数组的元素，将输出[3, 4, 1, 1, 0, 0]
        System.out.println("b数组的元素为："
                           + Arrays.toString(b));
        // 对b数组进行排序
        Arrays.sort(b);
        // 输出b数组的元素，将输出[0, 0, 1, 1, 3, 4]
        System.out.println("b数组的元素为："
                           + Arrays.toString(b));

    }

    public static void arraysUtil2() {
        int[] arr1 = new int[]{3, -4, 25, 16, 30, 18};
        // 对数组arr1进行并发排序
        Arrays.parallelSort(arr1);
        System.out.println(Arrays.toString(arr1));
        int[] arr2 = new int[]{3, -4, 25, 16, 30, 18};
        Arrays.parallelPrefix(arr2, new IntBinaryOperator() {
            // left代表数组中前一个所索引处的元素，计算第一个元素时，left为1
            // right代表数组中当前索引处的元素
            public int applyAsInt(int left, int right) {
                return left * right;
            }
        });
        System.out.println(Arrays.toString(arr2));
        int[] arr3 = new int[5];
        Arrays.parallelSetAll(arr3, new IntUnaryOperator() {
            // operand代表正在计算的元素索引
            public int applyAsInt(int operand) {
                return operand * 5;
            }
        });
        System.out.println(Arrays.toString(arr3));
    }


     class Maze3D {
         public void three() {
             // 定义并初始化一个3x4x5的三维数组
             int[][][] array = new int[3][4][5];

             // 为数组元素赋值
             for (int i = 0; i < 3; i++) {
                 for (int j = 0; j < 4; j++) {
                     for (int k = 0; k < 5; k++) {
                         array[i][j][k] = i * 100 + j * 10 + k;
                     }
                 }
             }

             // 打印数组元素
             for (int i = 0; i < 3; i++) {
                 for (int j = 0; j < 4; j++) {
                     for (int k = 0; k < 5; k++) {
                         System.out.print(array[i][j][k] + " ");
                     }
                     System.out.println();
                 }
                 System.out.println();
             }
        }
    }



}
