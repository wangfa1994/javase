package com.wf.a15输入输出.a08.parentChildren;

import java.io.Serializable;

public class PersonSerializable implements Serializable {

    private String personName;

    public PersonSerializable() {
    }

    public PersonSerializable(String personName) {
        this.personName = personName;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }
}
