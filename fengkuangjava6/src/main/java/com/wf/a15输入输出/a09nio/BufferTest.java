package com.wf.a15输入输出.a09nio;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;

/*
* Buffer类的使用
* */
public class BufferTest {

    /*
    *  Buffer的主要作用就是装入数据，然后输出数据（类似“竹筒”）。
    * 开始时Buffer的position为0，limit为capacity，
    * 程序可通过put()方法向Buffer中放入一些数据（或者从Channel中获取一些数据），
    * 每放入一些数据，Buffer的position相应地向后移动一些位置。
    * 当Buffer装入数据结束后，调用Buffer的flip()方法，
    * 该方法将limit设置为position所在位置，并将position设为0，
    * 这就使得Buffer的读写指针又移到了开始位置。也就是说，
    * Buffer调用flip()方法之后，Buffer为输出数据做好准备(读模式)；
    * 当Buffer输出数据结束后，Buffer调用clear()方法，
    * clear()方法不是清空Buffer的数据，它仅仅将position置为0，将limit置为capacity，
    * 这样为再次向Buffer中装入数据做好准备
    *
    * */

    public static void main(String[] args) {
        // 创建Buffer 指定大小后，不可变
        CharBuffer buff = CharBuffer.allocate(8);    // limit和capacity为8，position为0
        ByteBuffer.allocateDirect(8);
        System.out.println("capacity: " + buff.capacity());
        System.out.println("limit: " + buff.limit());
        System.out.println("position: " + buff.position());
        // 放入元素
        buff.put('a');
        buff.put('b');
        buff.put('c');
        // allocate方法
        //

        System.out.println("加入三个元素后，position = " + buff.position()); // limit和capacity为8，position为3
        //调用flip()方法 变更为读模式， limit设为position处，把position设为0，====> capacity为8 limit为3，position为0,此时limit后面的数据空间不可读(3~8),避免读取Buffer数据时读到null值
        buff.flip();
        System.out.println("执行flip()后，limit = " + buff.limit());
        System.out.println("position = " + buff.position());
        // 取出第一个元素
        System.out.println("第一个元素(position=0)：" + buff.get());  // 取出元素position后移，其余的不变 limit为3，capacity为8
        System.out.println("取出一个元素后，position = " + buff.position());
        // 调用clear方法,将position设为0，将limit设为与capacity相等
        buff.clear();     // 此时position为0，limit 和capacity为8
        System.out.println("执行clear()后，limit = " + buff.limit());
        System.out.println("执行clear()后，position = " + buff.position());
        System.out.println("执行clear()后，缓冲区内容并没有被清除：" + "第三个元素为：" + buff.get(2));    // 指针变更，数据没有变更，仍然可以读取。此时是绝对读取
        System.out.println("执行绝对读取后，position = " + buff.position());
        buff.put(2,'d');
        System.out.println("执行绝对写入后，position = " + buff.position());
    }

    /* Buffer常用方法
    * 1. int capacity()：返回Buffer的capacity大小
    * 2. boolean hasRemaining()：判断当前位置（position）和界限（limit）之间是否还有元素可供处理
    * 3. int limit()：返回Buffer的界限（limit）的位置
    * 4. Buffer limit(int newLt)：重新设置界限（limit）的值，并返回一个具有新的limit的缓冲区对象
    * 5. Buffer mark()：设置Buffer的mark位置，它只能在0和位置（position）之间做mark
    * 6. int position()：返回Buffer中的position值
    * 7. Buffer position(int newPs)：设置Buffer的position，并返回position被修改后的Buffer对象
    * 8. int remaining()：返回当前位置和界限（limit）之间的元素个数
    * 9. Buffer reset()：将位置（position）转到mark所在的位置
    * 10. Buffer rewind()：将位置（position）设置成0，取消设置的mark
    *
    *
    * Buffer抽象类并没有提供 get 和 put 方法，这两个方式是所有的子类进行提供的。用于向Buffer中放入数据和从Buffer中取出数据。
    * 当使用put()和get()方法放入、取出数据时，Buffer既支持对单个数据的访问，也支持对批量数据的访问（以数组作为参数）
    * 当使用put()和get()来访问Buffer中的数据时，分为相对和绝对两种，根据是否带参数来判断，参数表示决定
    *  1. 相对（Relative）：从Buffer的当前position处开始读取或写入数据，然后将位置（position）的值按处理元素的个数增加
    *  2. 绝对（Absolute）：直接根据索引向Buffer中读取或写入数据，使用绝对方式访问Buffer里的数据时，并不会影响位置（position）的值
    *
    *
    * */
}
