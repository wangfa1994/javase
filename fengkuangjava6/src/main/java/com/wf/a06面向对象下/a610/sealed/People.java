package com.wf.a06面向对象下.a610.sealed;

public sealed class People { // 在同一个源文件中可以省略permits列表



    private final class Teacher extends People{ // 可以是内部类

    }

}


non-sealed class  Student extends People{ // 也可以是外部类

}
