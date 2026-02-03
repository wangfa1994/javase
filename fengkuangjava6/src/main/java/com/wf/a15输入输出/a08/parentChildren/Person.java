package com.wf.a15输入输出.a08.parentChildren;

public class Person {
    private String personName;


    public Person() {
        System.out.println("父类无参构造器");
    }

    public Person(String personName) {
        this.personName = personName;
    }



    public String getPersonName() {
        return personName;
    }



    public void setPersonName(String personName) {
        this.personName = personName;
    }
}
