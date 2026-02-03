package com.wf.a18类加载机制和反射.a06.typeInterface;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

// Type 接口的使用
public class TypeExample<T> {

    // 各种不同类型的字段
    private Class<?> clazz; // Class 类型
    private List<String> stringList; // ParameterizedType
    private T genericField; // TypeVariable
    private List<String>[] genericArray; // GenericArrayType
    private List<? extends Number> wildcardList; // WildcardType (内部的 ? extends Number)

    public static void main(String[] args) throws NoSuchFieldException {
        Field[] fields = TypeExample.class.getDeclaredFields();

        for (Field field : fields) {
            Type genericType = field.getGenericType(); // 获取字段的通用类型
            System.out.println("字段名: " + field.getName());
            System.out.println("  类型: " + genericType.getClass().getSimpleName());
            System.out.println("  字符串表示: " + genericType);

            // 根据具体类型进行详细解析
            if (genericType instanceof ParameterizedType) {
                ParameterizedType pType = (ParameterizedType) genericType;
                System.out.println("  -> 原始类型: " + pType.getRawType());
                System.out.println("  -> 实际参数: " + java.util.Arrays.toString(pType.getActualTypeArguments()));
            } else if (genericType instanceof Class) {
                System.out.println("  -> 是一个具体的 Class");
            }
            // ... 可以类似地处理其他 Type 子类型
            System.out.println("---");
        }
    }

    /* ParameterizedType
    * 1. Type[] getActualTypeArguments(): 获取泛型参数列表。对于 Map<String, Integer>，返回 [String.class, Integer.class]
    * 2. Type getRawType():  获取原始类型。对于 Map<String, Integer>，返回 Map.class
    * 3. Type getOwnerType(): 获取其所有者类型（对于内部类）。例如，对于 Map.Entry<String, Integer>，所有者类型是 Map
    *
    * */

    /* TypeVariable
    * 1. Type[] getBounds(); 获取类型变量的上界。对于 T extends Number & Serializable，返回 [Number.class, Serializable.class]
    * 2. D getGenericDeclaration() :  返回声明此类型变量的泛型声明
    * 3. String getName();  获取类型变量的名字，如 "T"
    * 4. AnnotatedType[] getAnnotatedBounds();  返回表示此类型变量上边界的AnnotatedType数组，包括注解信息
    *
    *
    * */

    /* GenericArrayType
    * 1.   Type getGenericComponentType()  获取数组的泛型组件类型。对于 List<String>[]，返回 List<String>（一个 ParameterizedType）
    *
    * */

    /* WildcardType
    *  1. Type[] getUpperBounds();   获取通配符的上界。对于 ? extends Number，返回 [Number.class]。对于无界通配符 ?，返回 [Object.class]
    *  2.  Type[] getLowerBounds();  获取通配符的下界。对于 ? super Integer，返回 [Integer.class]
    * */
}
