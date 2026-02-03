package com.wf.a07.threadlocal;

import java.lang.ref.WeakReference;

public class WeakReferenceExample {

    static Object  object = new Object();

    public static void main(String[] args) {

        WeakReference<Object> objectWeakReference = new WeakReference<>(object);

        Object strongObject = objectWeakReference;
        object = null;
        System.gc();
        System.out.println("gc之后弱"+objectWeakReference.get());
        System.out.println("gc之后强"+strongObject);
    }
}
