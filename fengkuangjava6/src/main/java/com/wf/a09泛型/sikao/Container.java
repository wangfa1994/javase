package com.wf.a09泛型.sikao;

public class Container <E extends Person>{

    private E data;

    public Container(E data) {
        this.data = data;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }



}
