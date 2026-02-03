package com.wf.a06面向对象下.a67;

// 外部类和内部类重名了怎么办， 使用this进行区分
public class DiscernVariable {
    private String prop = "外部类的实例变量";
    private class InClass
    {
        private String prop = "内部类的实例变量";
        public void info()
        {
            String prop = "局部变量";
            // 通过 外部类类名.this.varName 访问外部类实例变量
            System.out.println("外部类的实例变量值：" + DiscernVariable.this.prop);
            // 通过 this.varName 访问内部类实例的变量
            System.out.println("内部类的实例变量值：" + this.prop);
            // 直接访问局部变量
            System.out.println("局部变量的值：" + prop);
        }
    }



    public void test()
    {
        /*
        * */
        InClass in = new InClass();
        in.info();
    }
    public static void main(String[] args)
    {
        Runnable runnable = () -> {
            System.out.println("lambda形式");
            System.out.println("this is run method");
        };
        new Thread(runnable).start();

        Object object = (Runnable)() -> {
            System.out.println("lambda形式");
            System.out.println("this is run method");
        };
        new DiscernVariable().test();
    }
}