package com.wf.a08集合.maps;

import java.util.TreeMap;

class R implements Comparable {
    int count;
    public R(int count) {
        this.count = count;
    }
    public String toString() {
        return "R[count:" + count + "]";
    }
    // 根据count来判断两个对象是否相等。
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj != null && obj.getClass() == R.class) {
            R r = (R) obj;
            return r.count == this.count;
        }
        return false;
    }
    // 根据count属性值来判断两个对象的大小。
    public int compareTo(Object obj) {
        R r = (R) obj;
        return count > r.count ? 1 : count < r.count ? -1 : 0;
    }
}


/*
* TreeMap是一个红黑树数据结构，每个key-value对即作为红黑树的一个节点。
* TreeMap存储key-value对（节点）时，需要根据key对节点进行排序。
* TreeMap可以保证所有的key-value对都处于有序状态。TreeMap也有两种排序方式自然排序和定制排序
* 两个key通过compareTo()方法返回0，TreeMap即认为这两个key是相等的
*
* */
public class TreeMapTest {
    public static void main(String[] args) {
        TreeMap tm = new TreeMap();
        tm.put(new R(3), "轻量级Java EE企业应用实战");
        tm.put(new R(-5), "疯狂Java讲义");
        tm.put(new R(9), "疯狂Android讲义");
        System.out.println(tm);
        // 返回该TreeMap的第一个Entry对象
        System.out.println(tm.firstEntry());
        // 返回该TreeMap的最后一个key值
        System.out.println(tm.lastKey());
        // 返回该TreeMap的比new R(2)大的最小key值。
        System.out.println(tm.higherKey(new R(2)));
        // 返回该TreeMap的比new R(2)小的最大的key-value对。
        System.out.println(tm.lowerEntry(new R(2)));
        // 返回该TreeMap的子TreeMap
        System.out.println(tm.subMap(new R(-1), new R(4)));
    }

    /*
    * 1. Map.Entry firstEntry()：返回该Map中最小key所对应的key-value对，如果该Map为空，则返回null
    * 2. Object firstKey()：返回该Map中的最小key值，如果该Map为空，则返回null
    * 3. Map.Entry lastEntry()：返回该Map中最大key所对应的key-value对，如果该Map为空或不存在这样的key-value对，则都返回null
    * 4. Object lastKey()：返回该Map中的最大key值，如果该Map为空或不存在这样的key，则都返回null
    * 5. Map.Entry higherEntry(Object key)：返回该Map中位于key后一位的key-value对（即大于指定key的最小key所对应的key-value对）。如果该Map为空，则返回null
    * 6. Object higherKey(Object key)：返回该Map中位于key后一位的key值（即大于指定key的最小key值）。如果该Map为空或不存在这样的key-value对，则都返回null
    * 7. Map.Entry lowerEntry(Object key)：返回该Map中位于key前一位的key-value对（即小于指定key的最大key所对应的key-value对）。如果该Map为空或不存在这样的key-value对，则都返回null
    * 8. Object lowerKey(Object key)：返回该Map中位于key前一位的key值（即小于指定key的最大key值）。如果该Map为空或不存在这样的key，则都返回null
    * 9. NavigableMap<K,V> subMap(K fromKey, boolean fromInclusive,K toKey,   boolean toInclusive)：返回该Map的子Map，其key的范围是从fromKey（是否包括取决于第二个参数）到toKey（是否包括取决于第四个参数
    * 10.SortedMap<K,V> subMap(K fromKey, K toKey): 返回该Map的子Map，其key的范围是从fromKey（包括）到toKey（不包括）
    * 11. SortedMap tailMap(Object fromKey)：返回该Map的子Map，其key的范围是大于fromKey（包括）的所有key
    * 12. NavigableMap<K,V> tailMap(K fromKey, boolean inclusive): 返回该Map的子Map，其key的范围是大于fromKey（是否包括取决于第二个参数）的所有key。
    * 13. SortedMap headMap(Object toKey)：返回该Map的子Map，其key的范围是小于toKey（不包括）的所有key
    * 14. NavigableMap<K,V> headMap(K toKey, boolean inclusive):返回该Map的子Map，其key的范围是小于toKey（是否包括取决于第二个参数的所有key
    *
    * 因为TreeMap中的key-value对是有序的，所以增加了访问第一个、前一个、后一个、最后一个key-value对的方法，并提供了几个从TreeMap中截取子TreeMap的方法
    * */
}

