package com.wf.a18类加载机制和反射.a03;


import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* Class类可以返回的信息*/
public class ClassTest {

    public static void main(String[] args) throws Exception {

        System.out.println("原生类型"+int.class.isPrimitive());
        System.out.println(void.class);


        // 下面代码可以获取ClassInfo对应的Class
        Class<ClassInfo> clazz = ClassInfo.class;
        // 获取该Class对象所对应类的全部构造器
        Constructor[] ctors = clazz.getDeclaredConstructors();
        System.out.println("ClassInfo的全部构造器如下：");
        for (Constructor c : ctors) {
            System.out.println(c);
        }
        // 获取该Class对象所对应类的全部public构造器
        Constructor[] publicCtors = clazz.getConstructors();
        System.out.println("ClassInfo的全部public构造器如下：");
        for (Constructor c : publicCtors) {
            System.out.println(c);
        }
        // 获取该Class对象所对应类的全部public方法
        Method[] mtds = clazz.getMethods();
        System.out.println("ClassInfo的全部public方法如下：");
        for (Method md : mtds) {
            System.out.println(md);
        }
        // 获取该Class对象所对应类的指定方法
        System.out.println("ClassInfo里带一个字符串参数的info()方法为："
                           + clazz.getMethod("info", String.class));
        // 获取该Class对象所对应类的上的全部注解
        Annotation[] anns = clazz.getAnnotations();
        System.out.println("ClassInfo的全部Annotation如下：");
        for (Annotation an : anns) {
            System.out.println(an);
        }
        System.out.println("该Class元素上的@SuppressWarnings注解为："
                           + Arrays.toString(clazz.getAnnotationsByType(SuppressWarnings.class)));
        System.out.println("该Class元素上的@Anno注解为："
                           + Arrays.toString(clazz.getAnnotationsByType(Anno.class)));
        // 获取该Class对象所对应类的全部内部类
        Class<?>[] inners = clazz.getDeclaredClasses();
        System.out.println("ClassInfo的全部内部类如下：");
        for (Class c : inners) {
            System.out.println(c);
            System.out.println(c.getGenericSuperclass());
        }
        // 使用Class.forName方法加载ClassInfo的Inner内部类
        Class inClazz = Class.forName("com.wf.a18类加载机制和反射.a03.ClassInfo$Inner");
        // 通过getDeclaringClass()访问该类所在的外部类
        System.out.println("inClazz对应类的外部类为：" +
                           inClazz.getDeclaringClass());
        System.out.println("ClassInfo的包为：" + clazz.getPackage());
        System.out.println("ClassInfo的父类为：" + clazz.getSuperclass());


        int modifiers = clazz.getModifiers();
        boolean aPublic = Modifier.isPublic(modifiers);
        System.out.println("是否被public修饰"+aPublic);
    }
    /* 用于获取Class对应类所包含的构造器
    * 1. Constructor<T> getConstructor(Class<?>... parameterTypes)  返回此Class对象对应类的、带指定形参列表的public构造器
    * 2. Constructor<?>[] getConstructors() 返回此Class对象对应类的所有public构造器
    * 3. Constructor<T> getDeclaredConstructor(Class<?>... parameterTypes) 返回此Class对象对应类的、带指定形参列表的构造器，与构造器的访问权限无关
    * 4. Constructor<?>[] getDeclaredConstructors() 返回此Class对象对应类的所有构造器，与构造器的访问权限无关
    *
    * 获取Class对应类所包含的方法
    * 1. Method getMethod(String name, Class<?>... parameterTypes) 返回此Class对象对应类的、带指定形参列表的public方法
    * 2. Method[] getMethods() 返回此Class对象所表示的类的所有public方法
    * 3. Method getDeclaredMethod(String name, Class<?>... parameterTypes) 返回此Class对象对应类的、带指定形参列表的方法，与方法的访问权限无关
    * 4. Method[] getDeclaredMethods() 返回此Class对象对应类的全部方法，与方法的访问权限无关
    *
    * 获取Class对应类所包含的成员变量
    * 1. Field getField(String name)：返回此Class对象对应类的,指定名称的public成员变量
    * 2. Field[] getFields()：返回此Class对象对应类的所有public成员变量
    * 3. Field getDeclaredField(String name)：返回此Class对象对应类的、指定名称的成员变量，与成员变量的访问权限无关
    * 4. Field[] getDeclaredFields()：返回此Class对象对应类的全部成员变量，与成员变量的访问权限无关
    *
    * 获取Class对应类上所包含的Annotation
    * 1. <A extends Annotation> A getAnnotation(Class<A> annotationClass) 获取该Class对象对应类上存在的、指定类型的Annotation；如果该类型的注解不存在，则返回null
    * 2. Annotation[] getAnnotations() 返回修饰该Class对象对应类上存在的所有Annotation (所有的)
    * 3. <A extends Annotation> A getDeclaredAnnotation(Class<A> annotationClass) Java 8新增的方法获取直接修饰该Class对象对应类的、指定类型的Annotation,不存在，则返回null
    * 4. Annotation[] getDeclaredAnnotations()：返回直接修饰该Class对应类的所有Annotation(直接的)
    * 5. <A extends Annotation> A[] getAnnotationsByType(Class<A> annotationClass) 由于Java8增加了重复注解功能，因此需要使用该方法获取修饰该类的、指定类型的多个Annotation
    * 6. <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> annotationClass) 由于Java 8增加了重复注解功能，因此需要使用该方法获取直接修饰该类的、指定类型的多个Annotation
    *
    * 访问该Class对象对应类包含的内部类
    * 1. Class<?>[] getDeclaredClasses()：返回该Class对象对应类里包含的全部内部类
    *
    * 该Class对象对应类所在的外部类
    * 1. Class<?> getDeclaringClass()：返回该Class对象对应类所在的外部类
    *
    * 该Class对象对应类所实现的接口
    * 1. Class<?>[] getInterfaces()：返回该Class对象对应类所实现的全部接口
    * Type[] getGenericInterfaces()
    *
    *
    * 该Class对象对应类所继承的父类
    * Class<? super T > getSuperclass()：返回该Class对象对应类的超类的Class对象
    * Type getGenericSuperclass()
     *
    * 获取Class对象对应类的基本信息( 修饰符 所在包 类名等)
    * 1. int getModifiers()：返回此类或接口的所有修饰符  public、protected、private、final、static、abstract等对应的常量组成，返回的整数应使用Modifier工具类的方法来解码，才可以获取真实的修饰符
    * 2. Package getPackage()：获取此类的包
    * 3. String getName()：以字符串形式返回此Class对象所表示的类的名称
    * 4. String getSimpleName()：以字符串形式返回此Class对象所表示的类的简称
    *
    * 判断该类是否为接口、枚举、注解类型等
    * 1. boolean isAnnotation()：返回此Class对象是否表示一个注解类型（由@interface定义）
    * 2. boolean isAnnotationPresent(Class<?extends Annotation>annotationClass)：判断此Class对象是否使用了Annotation修饰
    * 3. boolean isAnonymousClass()：返回此Class对象是否是一个匿名类
    * 4. boolean isArray()：返回此Class对象是否表示一个数组类
    * 5. boolean isEnum()：返回此Class对象是否表示一个枚举(enum关键字定义)
    * 6. boolean isInterface()：返回此Class对象是否表示一个接口(使用interface定义)
    * 7. boolean isInstance(Object obj)：判断obj是否是此Class对的实例，该方法可以完全代替instanceof操作符
    *
    *
    *
    *
    * */


    

}
