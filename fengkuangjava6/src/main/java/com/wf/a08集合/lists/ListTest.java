package com.wf.a08集合.lists;

import java.util.ArrayList;
import java.util.List;


/*
*  List 是 Collection的一个扩展
*
* */
public class ListTest {
    public static void main(String[] args) {
        //f1();
    }

    private static void f1() {
        List books = new ArrayList();
        // 向books集合中添加三个元素
        books.add(new String("轻量级Java EE企业应用实战"));
        books.add(new String("疯狂Java讲义"));
        books.add(new String("疯狂Android讲义"));
        System.out.println(books);
        // 将新字符串对象插入在第二个位置
        books.add(1, new String("疯狂Ajax讲义"));
        for (int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i));
        }
        // 删除第三个元素
        books.remove(2);
        System.out.println(books);
        // 判断指定元素在List集合中位置：输出1，表明位于第二位 ，判断的是equals方法，如果equals方法相同则表示对象相同
        System.out.println(books.indexOf(new String("疯狂Ajax讲义")));
        //将第二个元素替换成新的字符串对象
        books.set(1, new String("疯狂Java讲义"));
        System.out.println(books);
        //将books集合的第二个元素（包括）
        //到第三个元素（不包括）截取成子集合
        System.out.println(books.subList(1, 2));
    }

    /* List 增加了根据索引来插入、替换和删除集合元素的方法
    * 1. void add(int index, Object element)：将元素element插入到List集合的index处。
    * 2. boolean addAll(int index, Collection c)：将集合c所包含的所有元素都插入到List集合的index处
    * 3. Object get(int index)：返回集合index索引处的元素
    * 4. int indexOf(Object o)：返回对象o在List集合中第一次出现的位置索引
    * 5. int lastIndexOf(Object o)：返回对象o在List集合中最后一次出现的位置索引
    * 6. Object remove(int index)：删除并返回index索引处的元素
    * 7. Object set(int index, Object element)：将index索引处的元素替换成element对象，返回被替换的旧元素
    * 8. List subList(int fromIndex, int toIndex)：返回从索引fromIndex（包含）到索引toIndex（不包含）处所有集合元素组成的子集合
    *
    * java8 新增了lambda操作方法
    * 1. void replaceAll(UnaryOperator operator)：根据operator指定的计算规则重新设置List集合的所有元素。
    * 2. void sort(Comparator c)：根据Comparator参数对List集合的元素排序
    *
    *
    *
    * */


}
