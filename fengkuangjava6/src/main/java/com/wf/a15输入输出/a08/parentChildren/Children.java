package com.wf.a15输入输出.a08.parentChildren;

import java.io.Serializable;

public class Children  extends Person implements Serializable {

    private String childrenName;


    public Children(String childrenName,String personName) {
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
