package com.wf.a18类加载机制和反射.a03;

import java.lang.reflect.*;

/* Member 接口的使用案例 */
public class MemberExample {



    public static void main(String[] args) throws Exception {
       // Class<Student> clazz = Student.class;
        Class<Person> clazz = Person.class;

        // 1. 获取所有声明的字段 (包括 private 和 public),获取不到继承的，
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            // Field 是 Member 的子接口，所以可以调用 Member 的方法
            printMemberInfo(field);
            // 也可以向下转型为 Field 来使用特定方法
            System.out.println("   Type: " + field.getType().getSimpleName());
        }

        System.out.println("---------------");

        // 2. 获取所有声明的方法
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            printMemberInfo(method);
            // 向下转型为 Method 来使用特定方法
            System.out.println("   Return Type: " + method.getReturnType().getSimpleName());
        }

        System.out.println("---------------");

        // 3. 获取所有声明的构造函数
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            printMemberInfo(constructor);
            // 向下转型为 Constructor 来使用特定方法
            System.out.println("   Parameter Count: " + constructor.getParameterCount());
        }


        // 继承的通过
        Class<? super Person> superclass = clazz.getSuperclass();
        System.out.println(superclass);
        System.out.println(clazz.getGenericSuperclass());
    }

    // 一个通用方法，接受任何实现了 Member 接口的对象
    public static void printMemberInfo(Member member) {
        // 使用 Member 接口的通用方法
        System.out.println("Member Name: " + member.getName());
        System.out.println("Declaring Class: " + member.getDeclaringClass().getSimpleName());

        // 使用 Modifier 类解码修饰符
        int modifiers = member.getModifiers();
        System.out.println("Modifiers: " + Modifier.toString(modifiers));

        // 判断成员类型
        if (member instanceof Field) {
            System.out.println("Member Type: Field");
        } else if (member instanceof Method) {
            System.out.println("Member Type: Method");
        } else if (member instanceof Constructor) {
            System.out.println("Member Type: Constructor");
        }
    }
}
