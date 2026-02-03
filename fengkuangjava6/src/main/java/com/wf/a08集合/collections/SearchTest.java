package com.wf.a08集合.collections;

import java.util.ArrayList;
import java.util.Collections;

/*
*  查找和替换
* */
public class SearchTest {

    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(4);
        nums.add(3);
        nums.add(0);
        System.out.println(nums); // 输出:[2, 4, 3, 0]
        System.out.println(Collections.max(nums)); // 输出最大元素，将输出4
        System.out.println(Collections.min(nums)); // 输出最小元素，将输出0


        Collections.replaceAll(nums, 0, 1); // 将nums中的0使用1来代替
        System.out.println(nums); // 输出:[2, 4, 3, 1]
        // 判断4在List集合中出现的次数，返回1
        System.out.println(Collections.frequency(nums, 4));
        Collections.sort(nums); // 对nums集合排序
        System.out.println(nums); // 输出:[ 1, 2, 3, 4]
        //只有排序后的List集合才可用二分法查询，输出2
        System.out.println(Collections.binarySearch(nums, 3));

        ArrayList<Integer> children = new ArrayList<>();
        children.add(3);
        int i = Collections.indexOfSubList(nums, children);
        System.out.println("indexOfSubList: "+i);
        int i1 = Collections.lastIndexOfSubList(nums, children);
        System.out.println("lastIndexOfSubList: "+i1);

        Collections.fill(nums,3);
        System.out.println(nums);
    }

    /*
    * 1. binarySearch : 使用二分搜索法搜索指定的List集合，以获得指定对象在List集合中的索引。如果要使该方法可以正常工作，则必须保证List中的元素已经处于有序状态.
    * 2. max: 根据元素的自然顺序，返回给定集合中的最大元素.
    * 3. min: 根据元素的自然顺序，返回给定集合中的最小元素.
    * 4. fill： 使用指定元素obj替换指定List集合中的所有元素。
    * 5. frequency: 返回指定集合中指定元素的出现次数.
    * 6. indexOfSubList: 返回子List对象在父List对象中第一次出现的位置索引；如果父List中没有出现这样的子List，则返回-1
    * 7. lastIndexOfSubList: 返回子List对象在父List对象中最后一次出现的位置索引；如果父List中没有出现这样的子List，则返回-1
    * 8. replaceAll: 使用一个新值newVal替换List对象的所有旧值oldVal
    *
    * */
}
