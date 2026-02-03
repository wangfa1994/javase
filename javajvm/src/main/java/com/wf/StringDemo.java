package com.wf;

public class StringDemo {

    public static void main(String[] args) {
        String s = new String("j")+new String("j");

        String intern = s.intern();
        String s2 = "jj";

        System.out.println(intern == s2);
        System.out.println(intern == s);
    }
}
