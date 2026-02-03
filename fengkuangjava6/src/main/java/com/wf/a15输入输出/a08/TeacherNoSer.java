package com.wf.a15输入输出.a08;

public class TeacherNoSer implements java.io.Serializable {
    private String name;

    private PersonNoSerializable student;

    public TeacherNoSer(String name, PersonNoSerializable student) {
        this.name = name;
        this.student = student;
    }
    // 此处省略了name和student的setter和getter方法

    // name的setter和getter方法
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    // student的setter和getter方法
    public void setStudent(PersonNoSerializable student) {
        this.student = student;
    }

    public PersonNoSerializable getStudent() {
        return this.student;
    }
}
