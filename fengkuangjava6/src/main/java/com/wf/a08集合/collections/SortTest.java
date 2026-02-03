package com.wf.a08集合.collections;

import java.util.ArrayList;
import java.util.Collections;

/*
*  Collections的排序操作
*
* */
public class SortTest {
    public static void main(String[] args) {
        sortTest();
    }

    /*  排序操作  */
    private static void sortTest() {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(-5);
        nums.add(3);
        nums.add(0);
        System.out.println(nums); // 输出:[2, -5, 3, 0]
        Collections.reverse(nums); // 将List集合元素的次序反转
        System.out.println(nums); // 输出:[0, 3, -5, 2]

        Collections.sort(nums); // 将List集合元素的按自然顺序排序
        System.out.println(nums); // 输出:[-5, 0, 2, 3]

        Collections.shuffle(nums); // 将List集合元素的按随机顺序排序
        System.out.println(nums); // 每次输出的次序不固定

        Collections.swap(nums,0,1);

        System.out.println(nums); // 0 和 1 位置的数据进行交换

        Collections.rotate(nums,1); // 当distance为正数时，将list集合的后distance个元素"整体"移到前面
        System.out.println(nums);
        Collections.rotate(nums,-1);
        System.out.println(nums);


    }
    /*
    *  1. void reverse(List list)：反转指定List集合中元素的顺序
    *  2. void shuffle(List list)：对List集合元素进行随机排序 (洗牌操作)
    *  3. void sort(List list)：根据元素的自然顺序对指定List集合的元素按升序进行排序
    *  4. void sort(List list)：根据元素的自然顺序对指定List集合的元素按升序进行排序
    *  5. void sort(List list, Comparator c)：根据指定Comparator产生的顺序对List集合元素进行排序
    *  6. void swap(List list, int i, int j)：将指定List集合中的i处元素和j处元素进行交换
    *  7. void rotate(List list, int distance)：当distance为正数时，将list集合的后distance个元素“整体”移到前面；当distance为负数时，将list集合的前distance个元素“整体”移到后面。该方法不会改变集合的长度
    * */
}
