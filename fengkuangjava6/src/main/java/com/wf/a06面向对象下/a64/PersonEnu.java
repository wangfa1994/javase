package com.wf.a06面向对象下.a64;

// 不可变类

class NameEnu
{
    private String firstName;
    private String lastName;
    public NameEnu(){}
    public NameEnu(String firstName , String lastName)
    {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    // 省略firstName、lastName的setter和getter方法
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }
    public String getFirstName()
    {
        return this.firstName;
    }
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }
    public String getLastName()
    {
        return this.lastName;
    }
}

public class PersonEnu {
    private final NameEnu name;
    public PersonEnu(NameEnu name)
    {
        this.name = new NameEnu(name.getFirstName(),name.getLastName()); // 修改这个重新创建，不是用外层的，这样的话就无法更改了
    }
    public NameEnu getName()
    {
        return new NameEnu(name.getFirstName(),name.getLastName()); //返回一个匿名对象，通过内部name出来的，这样的话就避免了获取更改
    }
    public static void main(String[] args)
    {
        Name n = new Name("悟空", "孙");
        Person p = new Person(n);
        // Person对象的name的firstName值为"悟空"
        System.out.println(p.getName().getFirstName());
        // 改变Person对象name的firstName值
        n.setFirstName("八戒");
        // Person对象的name的firstName值被改为"八戒"
        System.out.println(p.getName().getFirstName());
    }

    /*如果需要设计一个不可变类，尤其要注意其引用类型的成
员变量，如果引用类型的成员变量的类是可变的，就必须采取必要的
措施来保护该成员变量所引用的对象不会被修改，这样才能创建真正
的不可变类*/
}