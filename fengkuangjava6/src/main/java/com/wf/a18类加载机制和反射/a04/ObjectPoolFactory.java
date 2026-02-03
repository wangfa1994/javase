package com.wf.a18类加载机制和反射.a04;

import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/*
 *  使用反射通过构造器类创建对象 一般用在工厂用于创建对象
 * */
public class ObjectPoolFactory {

    // 定义一个对象池，前面是对象名，后面是实际对象
    private Map<String, Object> objectPool = new HashMap<>();

    // 定义一个创建对象的方法
    // 该方法只要传入一个字符串类名，程序可以根据该类名生成Java对象
    private Object createObject(String clazzName) throws Exception {
        // 根据字符串来获取对应的Class对象
        Class<?> clazz = Class.forName(clazzName);
        // 使用clazz对应类的默认构造器创建实例
        return clazz.getConstructor().newInstance();
    }

    // 该方法根据指定文件来初始化对象池 ， 它会根据配置文件来创建对象
    public void initPool(String fileName) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        try (
                FileInputStream fis = new FileInputStream(fileName)
        ) {
            Properties props = new Properties();
            props.load(fis);
            for (String name : props.stringPropertyNames()) {
                // 每取出一对key-value对，就根据value创建一个对象
                // 调用createObject()创建对象，并将对象添加到对象池中
                objectPool.put(name, createObject(props.getProperty(name)));
            }
        } catch (Exception ex) {
            System.out.println("读取" + fileName + "异常");
        }
    }

    public Object getObject(String name) {
        // 从objectPool中取出指定name对应的对象
        return objectPool.get(name);
    }

    public static void main(String[] args) throws Exception {
        ObjectPoolFactory pf = new ObjectPoolFactory();
        pf.initPool("./fengkuangjava6/src/main/java/com/wf/a18类加载机制和反射/a04/obj.txt");
        System.out.println(pf.getObject("a"));
        System.out.println(pf.getObject("b"));
    }

    /*
     *  这种使用配置文件来配置对象，然后由程序根据配置文件来创建对象的方式非常有用，
     * Spring框架就采用这种方式大大简化了Java EE应用的开发。
     * Spring采用的是XML配置文件——毕竟属性文件能配置的信息太有限了，而XML配置文件能配置的信息就丰富多了
     * */

    public static void parameter() throws Exception {
        // 获取JFrame对应的Class对象
        Class<?> jframeClazz = Class.forName("javax.swing.JFrame");
        // 获取JFrame中带一个字符串参数的构造器
        Constructor ctor = jframeClazz.getConstructor(String.class);
        // 调用Constructor的newInstance方法创建对象
        Object obj = ctor.newInstance("测试窗口");
        // 输出JFrame对象
        System.out.println(obj);
    }

}
