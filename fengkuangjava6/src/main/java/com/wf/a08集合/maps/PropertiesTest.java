package com.wf.a08集合.maps;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/*
*  Properties类是Hashtable类的子类，该对象在处理属性文件时特别方便。
*  Properties类可以把Map对象和属性文件关联起来，从而可以把Map对象中的key-value对写入属性文件中，也可以把属性文件中的“属性名=属性值”加载到Map对象中。
*  Properties里的key、value都是字符串类型。相当于一个key、value都是String类型的Map
*
* Properties可以把key-value对以XML文件的形式保存起来，也可以从XML文件中加载key-value对
* */
public class PropertiesTest {

    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        // 向Properties中增加属性
        props.setProperty("username", "yeeku");
        props.setProperty("password", "123456");
        // 将Properties中的key-value对保存到a.ini文件中
        props.store(new FileOutputStream("./fengkuangjava6/propertiesTest.ini"), "comment line");   //
        // 新建一个Properties对象
        Properties props2 = new Properties();
        // 向Properties中增加属性
        props2.setProperty("gender", "male");
        // 将a.ini文件中的key-value对追加到props2中
        props2.load(new FileInputStream("./fengkuangjava6/propertiesTest.ini"));
        System.out.println(props2);
    }

    /*
    *  1. String getProperty(String key)：获取Properties中指定属性名对应的属性值，类似于Map的get（Object key）方法
    *  2. String getProperty(String key, String defaultValue)：该方法与前一个方法基本相似。该方法多一个功能，如果Properties中不存在指定的key时，则该方法指定默认值
    *  3. Object setProperty(String key, String value)：设置属性值，类似于Hashtable的put()方法。
    *  4. void load(InputStream inStream)：从属性文件（以输入流表示）中加载key-value对，把加载到的key-value对追加到Properties里（Properties是Hashtable的子类，它不保证key-value对之间的次序）
    *  5. void store(OutputStream out, String comments) ： 将Properties中的key-value对输出到指定的属性文件（以输出流表示）中
    *
    * */
}
