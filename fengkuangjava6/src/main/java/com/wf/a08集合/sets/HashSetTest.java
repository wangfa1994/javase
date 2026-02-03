package com.wf.a08集合.sets;

import java.util.HashSet;

// 类A的equals方法总是返回true，但没有重写其hashCode()方法
class A {
    public boolean equals(Object obj) {
        return true;  // 即使重写了equals方法返回true，仍然会被认为两个对象，因为hashcode不同
    }
}

// 类B的hashCode()方法总是返回1，但没有重写其equals()方法
class B {
    public int hashCode() { //重写了hashCode但是没有equals方法的相同，也是会认为不同的对象
        return 1;
    }
}

// 类C的hashCode()方法总是返回2，且重写其equals()方法总是返回true
class C {
    public int hashCode() {   // 所有的hashcode都返回2，所有的equal都返回true，所以对象永远会认为是相同的。
        return 2;
    }

    public boolean equals(Object obj) {
        return true;
    }
}


/*
*   HashSet判断集合元素相同的标准
*
* HashSet集合判断两个元素相等的标准是两个对象通过equals()方法比较相等，并且两个对象的hashCode()方法返回值也相等
* */
public class HashSetTest {

    public static void main(String[] args) {
        HashSet books = new HashSet();
        // 分别向books集合中添加两个A对象，两个B对象，两个C对象
        books.add(new A());
        books.add(new A()); // 因为A的hash不同，equals相同，所以会放入两个
        books.add(new B());
        books.add(new B()); // 因为B的hash相同 ，但是equals不同 所以会放入两个
        books.add(new C());
        books.add(new C()); // 因为hash相同，equals相同也相同，所以会认为是一个
        System.out.println(books);
    }
    /*
    * 如果两个对象通过equals方法返回了true，但是对应的Hashcode方法返回了不同的值，这会导致hashSet会把两个对象保存在不同的位置，从而使这两个对象都可以添加成功。这与set集合的规则冲突。
    *
    * 如果两个对象的hashcode方法返回了相同的hashcode，但是通过equals方法返回了false，则更麻烦，因为相同的hashcode，会试图把他们存储在同一个位置，但又不能放在
    * 同一个位置，所以实际上会在这个位置上用链式结构保存多个对象，而hashSet在访问集合元素时也是根据元素的hashcode值来快速定位的。如果具有相同的hashcode，但不是相同元素
    * 则会导致新能下降。
    * HashSet中每个能存储元素的槽位，被称为桶。如果多个元素的hashcode值相同，通过equal比较为false，则就需要在一个桶里存放多个元素，这样就会导致性能下降。
    * */
}
