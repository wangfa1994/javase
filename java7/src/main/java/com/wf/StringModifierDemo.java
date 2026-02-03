package com.wf;

import java.io.IOException;
import java.lang.reflect.Field;

public class StringModifierDemo {

    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException, IOException {
        String value = "hello";

        System.out.println(value.hashCode());
        Field value1 = String.class.getDeclaredField("value");
        value1.setAccessible(true);

        value1.set(value,"word".toCharArray());

        System.out.println(value);
        System.out.println(value.hashCode());
        System.in.read();
    }
}
