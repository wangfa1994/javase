package com.wf.a15输入输出.a08.parentChildren;

import java.io.Serializable;

public class ChildrenPersonSer extends PersonSerializable implements Serializable {

    private String childrenName;


    public ChildrenPersonSer(String childrenName) {
        this.childrenName = childrenName;
    }

    public ChildrenPersonSer(String personName, String childrenName) {
        super(personName);
        this.childrenName = childrenName;
    }

    public String getChildrenName() {
        return childrenName;
    }

    public void setChildrenName(String childrenName) {
        this.childrenName = childrenName;
    }
}
