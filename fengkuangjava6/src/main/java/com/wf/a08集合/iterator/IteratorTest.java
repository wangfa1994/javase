package com.wf.a08集合.iterator;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

public class IteratorTest {

    public static void main(String[] args) {
        // 创建集合、添加元素的代码与前一个程序相同
        Collection books = new HashSet();
        books.add("轻量级Java EE企业应用实战");
        books.add("疯狂Java讲义");
        books.add("疯狂Android讲义");
        // 获取books集合对应的迭代器
        Iterator it = books.iterator();
        while (it.hasNext()) {
            // it.next()方法返回的数据类型是Object类型，因此需要强制类型转换
            String book = (String) it.next();
            System.out.println(book);
            if (book.equals("疯狂Java讲义")) {
                // 从集合中删除上一次next方法返回的元素
                it.remove();
            }
            // 对book变量赋值，不会改变集合元素本身
            book = "测试字符串";   //
        }
        System.out.println(books);

        System.out.println("使用对象进行修改，还是不会改变集合元素本身，但是对象的内容可以是被替换的");

        Collection persons = new HashSet();
        persons.add(new Person("person1"));
        persons.add(new Person("person2"));
        persons.add(new Person("person3"));
        System.out.println(persons);
        Iterator its = persons.iterator();
        while (its.hasNext()) {
            Person person = (Person) its.next();
            System.out.println(person);
            if (person.getName().equals("person3")) {
                // 从集合中删除上一次next方法返回的元素
                its.remove();
            }
            // 对book变量赋值，不会改变集合元素本身 ,不要轻易去改变元素中的内容，可能会导致找不到这个元素或者出现相同的元素，他的位置和hashcode有关，改了相关字段不会重新hash
            person.setName("测试字符串");
            //person = new Person("测试字符串");
        }
        System.out.println(persons);

    }
}




class Person{

    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
