package com.wf.a14注解.javacDealAnn;

public class Test {

    /*
    *  rem 使用HibernateAnnotationProcessor作为APT处理Person.java中的Annotation
    * javac -processor HibernateAnnotationProcessor Person.java
    * cmd
    *
    *
    * */

    /*
    *  编译时处理注解
    *
    * Java提供的javac.exe工具有一个-processor选项，该选项可指定一个注解处理器，
    * 如果在编译Java源文件时通过该选项指定了注解处理器，那么这个注解处理器将会在编译时提取并处理Java源文件中的注解。
    * 每个注解处理器都需要实现javax.annotation.processing包下的Processor接口。
    * 不过实现该接口必须实现它里面所有的方法
    * ，因此通常会采用继承AbstractProcessor的方式来实现注解处理器。一个注解处理器可以处理一种或者多种注解类型
    *
    * */


    /**
     * APT根据源文件中的注解来生成额外的文件，下面将定义3种注解类型，分别用于修饰持久化类、标识属性和普通成员属性
     *
     * Person类是一个非常普通的Java类，但这个普通的Java类中使用了@Persistent、@Id和@Property三个注解进行修饰。
     * 下面为这三个注解提供一个APT工具，该工具的功能是根据注解来生成一个Hibernate映射文件
     * */

    /**
     * 提供了上面的注解处理器类之后，接下来就可使用带-processor选项的javac.exe命令来编译Person.java了
    *
    * */



}
