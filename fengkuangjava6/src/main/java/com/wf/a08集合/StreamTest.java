package com.wf.a08集合;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// 使用stream操作集合
public class StreamTest {
    public static void main(String[] args) {
        streamDemo();
        intStream();
        stream();

    }

    public static void stream() {
        Stream<Object> st = Stream.builder().add("a").add("b").add("d").add("C").build();
        List<String> stringList = new ArrayList<>();
        Stream<String> streamList = stringList.stream();
        Set<String> stringSet = new HashSet<>();
        Stream<String> streamSet = stringSet.stream();
        streamSet.filter(item->item.equals("a"));
        streamSet.mapToInt(item ->{
            return Integer.valueOf(item);
        });
        Stream<Integer> integerStream = streamSet.map((String item) -> {
            return Integer.valueOf(item);
        });

        String append = "s";
        streamSet.reduce(append, new BinaryOperator<String>() {
            @Override
            public String apply(String s, String s2) {
                return null;
            }
        });
    }

    public static void intStream() {
        IntStream is = IntStream.builder()
                .add(20)
                .add(13)
                .add(-2)
                .add(18)
                .build();
        // 下面调用聚集方法的代码每次只能执行一个
       /* System.out.println("is所有元素的最大值：" + is.max().getAsInt());
        System.out.println("is所有元素的最小值：" + is.min().getAsInt());
        System.out.println("is所有元素的总和：" + is.sum());
        System.out.println("is所有元素的总数：" + is.count());
        System.out.println("is所有元素的平均值：" + is.average());
        System.out.println("is所有元素的平方是否都大于20:"
                           + is.allMatch(ele -> ele * ele > 20));
        System.out.println("is是否包含任何元素的平方大于20:"
                           + is.anyMatch(ele -> ele * ele > 20));*/
        // 将is映射成一个新Stream，新Stream的每个元素是原Stream元素的2倍+1
        IntStream newIs = is.map(ele -> ele * 2 + 1);
        // 使用方法引用的方式来遍历集合元素
        newIs.forEach(System.out::println); // 输出41 27 -3 37
    }

    public static void streamDemo(){
        List<String> list = List.of("1","2","3");
        Set<String> collect = list.stream().filter(item -> item.equals("2")).collect(Collectors.toSet());
        System.out.println(collect);
        List<String> collect1 = list.stream().map(item -> item + "a").collect(Collectors.toList());
        System.out.println(collect1);
    }


    /* Java 8还新增了Stream、IntStream、LongStream、DoubleStream等流式API，这些API代表多个支持串行和并行聚集操作的元素。
    上面4个接口中，Stream是一个通用的流接口，而IntStream、LongStream、DoubleStream则代表元素类型为int、long、double的流
    *
    Java 8还为上面每个流式API提供了对应的Builder，例如Stream.Builder 、 IntStream.Builder 、 LongStream.Builder 、
    DoubleStream.Builder，开发者可以通过这些Builder来创建对应的流. 通过四个步骤使用流
     1. 使用Stream或XxxStream的builder()类方法创建该Stream对应的Builder
     2. 重复调用Builder的add()方法向该流中添加多个元素
     3. 调用Builder的build()方法获取对应的Stream
     4. 调用Stream的聚集方法
    *
    这是独立使用的，如果和集合联合使用，可以使用java8 Collection提供的stream方法得到Stream。
    Stream方法存在两个特征
    1. 有状态的方法：这种方法会给流增加一些新的属性，比如元素的唯一性、元素的最大数量、保证元素以排序的方式被处理等。有状态的方法往往需要更大的性能开销。
    2. 短路方法：短路方法可以尽早结束对流的操作，不必检查所有的元素


    Stream提供了大量的方法进行聚集操作，这些方法既可以是“中间的”（intermediate），也可以是“末端的”（terminal）。
    中间方法：中间操作允许流保持打开状态，并允许直接调用后续方法。上面程序中的map()方法就是中间方法。中间方法的返回值是另外一个流
    末端方法：末端方法是对流的最终操作。当对某个Stream执行末端方法后，该流将会被“消耗”且不再可用。sum()、count()、average()等方法都是末端方法。


     */

    /*
    * Stream 的中间方法
    * 1. filter(Predicate predicate)：过滤Stream中所有不符合predicate的元素
    * 2. mapToXxx(ToXxxFunction mapper)：使用ToXxxFunction对流中的元素执行一对一的转换，该方法返回的新流中包含了ToXxxFunction转换生成的所有元素
    * 3. peek(Consumer action)：依次对每个元素执行一些操作，该方法返回的流与原有流包含相同的元素。该方法主要用于调试
    * 4. distinct()：该方法用于排序流中所有重复的元素（判断元素重复的标准是使用equals()比较返回true）。这是一个有状态的方法
    * 5. sorted()：该方法用于保证流中的元素在后续的访问中处于有序状态。这是一个有状态的方法
    * 6. limit(long maxSize)：该方法用于保证对该流的后续访问中最大允许访问的元素个数。这是一个有状态的、短路方法。
    *
    * Stream 的末端方法
    * 1. forEach(Consumer action)：遍历流中所有元素，对每个元素执行action
    * 2. toArray()：将流中所有元素转换为一个数组
    * 3. reduce()：该方法有三个重载的版本，都用于通过某种操作来合并流中的元素
    * 4. min()：返回流中所有元素的最小值
    * 5. max()：返回流中所有元素的最大值
    * 6. count()：返回流中所有元素的数量
    * 7. anyMatch(Predicate predicate)：判断流中是否至少包含一个元素符合Predicate条件
    * 8. allMatch(Predicate predicate)：判断流中是否每个元素都符合Predicate条件
    * 9. noneMatch(Predicate predicate)：判断流中是否所有元素都不符合Predicate条件
    * 10. findFirst()：返回流中的第一个元素
    * 11. findAny()：返回流中的任意一个元素
    * 12. collection():将流进行聚集
    * */
}
