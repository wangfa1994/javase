package com.wf.a08集合.sets;

import java.util.Comparator;
import java.util.Date;
import java.util.TreeSet;


// TreeSet 采用红黑树的数据结构来进行保存元素 TreeSet支持两种排序方法
public class TreeSetTest {


    public static void main(String[] args) {
        //f1();
//        f2();
        f3();
    }

    // TreeSet并不是根据元素的插入顺序进行排序的，而是根据元素实际值的大小来进行排序的，使用红黑树存储
    public static void f1(){
        TreeSet nums = new TreeSet();
        Comparator comparator = nums.comparator();
        // 向TreeSet中添加四个Integer对象
        nums.add(5);
        nums.add(2);
        nums.add(10);
        nums.add(-9);
        // 输出集合元素，看到集合元素已经处于排序状态
        System.out.println(nums);
        // 输出集合里的第一个元素
        System.out.println(nums.first()); // 输出-9
        // 输出集合里的最后一个元素
        System.out.println(nums.last());  // 输出10
        // 返回小于4的子集，不包含4   返回此Set的子集由小于toElement的元素组成
        System.out.println(nums.headSet(4)); // 输出[-9, 2]
        // 返回大于5的子集，如果Set中包含5，子集中还包含5  返回此Set的子集，由大于或等于fromElement的元素组成
        System.out.println(nums.tailSet(5)); // 输出 [5, 10]
        // 返回大于等于-3，小于4的子集。  返回此Set的子集合，范围从fromElement（包含）到toElement（不包含）
        System.out.println(nums.subSet(-3 , 4)); // 输出[2]

        // 返回集合中位于指定元素之前的元素（即小于指定元素的最大元素，参考元素不需要是TreeSet集合里的元素）
        System.out.println(nums.lower(2));

        // 返回集合中位于指定元素之后的元素（即大于指定元素的最小元素，参考元素不需要是TreeSet集合里的元素）
        System.out.println(nums.higher(2));
        //

    }

    public static void f2(){
        TreeSet<Error> ts = new TreeSet<>();
        ts.add(new Error());
    // 在自然排序时，集合元素必须实现Comparable接口，否则将会引发运行时异常：ClassCastException——因此，TreeSet要求自然排序的集合元素必须都实现该接口
    }


    public static void f3(){
        TreeSet ts = new TreeSet();
        // 向TreeSet集合中添加两个对象
        ts.add(new String("疯狂Java讲义"));
        ts.add(new Date());
        // 大部分类在实现compareTo(Object obj)方时，都需要将被比较对象obj强制类型转换成相同类型，因为只有相同类的两个实例才会比较大小
        // 求集合中的其他元素与该元素是同一个类的实例，否则也会引发ClassCastException异常

        // 不同的类想要放入到同一个TreeSet是否有办法，有，自定义实现Comparable接口，且实现compareTo(Object obj)方法没有进行强制类型转换
    }
}
class  Error{

}

/* TreeSet 相关方法
*  1. Comparator comparator()：如果TreeSet采用了定制排序，则该方法返回定制排序所使用的Comparator；如果TreeSet采用了自然排序，则返回null
*  2. Object first()：返回集合中的第一个元素
*  3. Object last()：返回集合中的最后一个元素
*  4. Object lower(Object e)：返回集合中位于指定元素之前的元素（即小于指定元素的最大元素，参考元素不需要是TreeSet集合里的元素）
*  5. Object higher(Object e)：返回集合中位于指定元素之后的元素（即大于指定元素的最小元素，参考元素不需要是TreeSet集合里的元素）
*  6. SortedSet  subSet(Object  fromElement,  Object toElement)：返回此Set的子集合，范围从fromElement（包含）到toElement（不包含）
*  7. SortedSet headSet(Object toElement)：返回此Set的子集，由小于toElement的元素组成。
*  8. SortedSet tailSet(Object fromElement)：返回此Set的子集，由大于或等于fromElement的元素组成
*
*
*
* */


