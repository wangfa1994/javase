package com.wf.a06面向对象下.a69;

public enum GenderUpgrade {

    //public static final GenderUpgrade MALE = new GenderUpgrade("男");
    //public static final GenderUpgrade FEMALE = new GenderUpgrade("女");

        // 此处的枚举值必须调用对应构造器来创建,用来防止Gender中的实例变量直接被修改
        MALE("男"),FEMALE("女");
        private final String name;
        // 枚举类的构造器只能使用private修饰
         GenderUpgrade(String name)
        {
            this.name = name;
        }
        public String getName()
        {
            return this.name;
        }
}
