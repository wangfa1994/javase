package com.wf.a14注解.repeat;

@FkTag(age = 5)
@FkTag(name = "疯狂Java", age = 9)
//@FkTags({@FkTag(age=5),@FkTag(name="疯狂Java" , age=9)}) // 使用容器的方式 JDK8 之前的写法
public class FkTagTest {
    public static void main(String[] args) {
        Class<FkTagTest> clazz = FkTagTest.class;
		/* 使用Java 8新增的getDeclaredAnnotationsByType()方法获取修饰FkTagTest类的多个@FkTag注解 */
        FkTag[] tags = clazz.getDeclaredAnnotationsByType(FkTag.class);
        // 遍历修饰FkTagTest类的多个@FkTag注解
        for (FkTag tag : tags) {
            System.out.println(tag.name() + "-->" + tag.age());
        }
		/* 使用传统的getDeclaredAnnotation()方法获取修饰FkTagTest类的@FkTags注解 */
        FkTags container = clazz.getDeclaredAnnotation(FkTags.class);
        System.out.println(container);
    }
    /*
    * 重复注解只是一种简化写法，这种简化写法是一种假象：多个重复注解其实会被作为“容器”注解的value成员变量的数组元素。
    * 例如上面的重复的@FkTag注解其实会被作为@FkTags注解的value成员变量的数组元素处理
    * */
}
