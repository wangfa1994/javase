package com.wf.a09泛型.sikao;

public class ContainerChar <E extends CharSequence>{

    private E data;

    public ContainerChar(E data) {
        this.data = data;
    }

    public E getData(){
        return data;
    }

    public void setData(E e){
        data = e;
    }
}
