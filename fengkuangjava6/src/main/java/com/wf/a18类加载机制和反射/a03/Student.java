package com.wf.a18类加载机制和反射.a03;

public  class Student {
    private String name;
    public int age;

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }
}