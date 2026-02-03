package com.wf.a08集合.maps;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
*  map的基本使用
* 所有的Map实现类都重写了toString()方法，调用Map对象的toString()方法总是返回如下格式的字符串：{key1=value1，key2=value2...}
*
* Map集合最典型的用法就是成对地添加、删除key-value对，接下来即可判断该Map中是否包含指定key，是否包含指定value，也可以通
过Map提供的keySet()方法获取所有key组成的集合，进而遍历Map中所有的key-value对
*
*
* */
public class MapTest {

    public static void main(String[] args) {
        Map map = new HashMap();
        // 成对放入多个key-value对
        map.put("疯狂Java讲义", 109);
        map.put("疯狂iOS讲义", 10);
        map.put("疯狂Ajax讲义", 79);
        // 多次放入的key-value对中value可以重复
        map.put("轻量级Java EE企业应用实战", 109);
        // 放入重复的key时，新的value会覆盖原有的value
        // 如果新的value覆盖了原有的value，该方法返回被覆盖的value
        System.out.println(map.put("疯狂iOS讲义", 99)); // 输出10
        System.out.println(map); // 输出的Map集合包含4个key-value对,替换后的换成了99
        // 判断是否包含指定key
        System.out.println("是否包含值为 疯狂iOS讲义 key：" + map.containsKey("疯狂iOS讲义")); // 输出true
        // 判断是否包含指定value
        System.out.println("是否包含值为 99 value：" + map.containsValue(99)); // 输出true
        // 获取Map集合的所有key组成的集合，通过遍历key来实现遍历所有key-value对 ,这种方式效率比较低
        System.out.println("遍历-----");
        Set set1 = map.keySet(); // KeySet就像一个"虚拟集合"，它不存储实际数据，而是提供了一套访问接口，当调用这些接口时，实时地从HashMap的底层数组中提取需要的key信息
        System.out.println(set1.toString()); // 端点查看，利用的keySet视图，自己内置的Set实现KeySet内部类
        for (Object key : map.keySet()) {
            // map.get(key)方法获取指定key对应的value
            System.out.println(key + "-->" + map.get(key));
        }
        System.out.println("遍历-----");
        Set<Map.Entry> set = map.entrySet();
        for (Map.Entry o : set) {
            System.out.println(o.getKey() + "-->" + o.getValue());
        }


        map.remove("疯狂Ajax讲义"); // 根据key来删除key-value对。
        System.out.println("移除之后打印:"+map); // 输出结果不再包含 疯狂Ajax讲义=79 的key-value对
    }

    /*
    *  1. void clear()：删除该Map对象中的所有key-value对
    *  2. boolean containsKey(Object key)：查询Map中是否包含指定的key，如果包含则返回true
    *  3. boolean containsValue(Object value)：查询Map中是否包含一个或多个value，如果包含则返回true
    *  4. Set entrySet()：返回Map中包含的key-value对所组成的Set集合，每个集合元素都是Map.Entry（Entry是Map的内部类）对象
    *  5. Object get(Object key)：返回指定key所对应的value；如果此Map中不包含该key，则返回null
    *  6. boolean isEmpty()：查询该Map是否为空（即不包含任何key-value对），如果为空则返回true
    *  7. Set keySet()：返回该Map中所有key组成的Set集合。 这个Set 是HashMap内部自己实现的Set 利用了entrySet
    *  8. Collection values()：返回该Map里所有value组成的Collection  HashMap中 AbstractCollection 的内部实现 利用了entrySet
    *  9. int size()：返回该Map里的key-value对的个数。
    *  10. Object put(Object key,Object value)：添加一个key-value对，如果当前Map中已有一个与该key相等的key-value对，则新的key-value对会覆盖原来的key-value对
    *  11. void putAll(Map m)：将指定Map中的key-value对复制到本Map中
    *  12. Object remove(Object key)：删除指定key所对应的key-value对，返回被删除key所关联的value，如果该key不存在，则返回null
    *  13. boolean remove(Object key, Object value)：这是Java 8新增的方法，删除指定key、value所对应的key-value对。如果从该Map中成功地删除该key-value对，该方法返回true，否则返回false
    *
    * Map中包括一个内部类Entry，该类封装了一个key-value对。Entry包含如下三个方法。
    * 1. Object getKey()：返回该Entry里包含的key值。
    * 2. Object getValue()：返回该Entry里包含的value值。
    * 3. Object setValue(V value)：设置该Entry里包含的value值，并返回新设置的value值
    *
    * */

}
