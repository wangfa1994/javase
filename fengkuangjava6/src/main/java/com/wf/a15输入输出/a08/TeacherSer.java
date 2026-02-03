package com.wf.a15输入输出.a08;

import java.io.Serializable;

public class TeacherSer implements Serializable {
    private String name;
    private Person student;


    public TeacherSer(String name, Person student) {
        this.name = name;
        this.student = student;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Person getStudent() {
        return student;
    }

    public void setStudent(Person student) {
        this.student = student;
    }
}
