package com.wf.a04流程控制与数组;

public class SwitchDemo {


    /* 老版本 与 12版本之后的对比 */
    public static void main(String[] args) {
        SwitchDemo demo = new SwitchDemo();
        Dog dog = demo.new Dog();
        System.out.println(dog);
        doclass(dog);
        System.out.println("===================");
        doField();

        args = new String[]{"A", "B"};
        String type = args[0];
        switch (type) {
            case "A":
                System.out.println("A");
            case "B":
                System.out.println("B");
                break; // 忘记写导致意外贯穿（Fall-through）的问题
            case "C", "D":
                System.out.println("C");
        }
        // 新版格式，并且，新版和老版的case 都可以匹配多个值了。
        switch (type) {
            case "A" -> System.out.println("A");
            case "B", "C" -> { // 12预览版 ，17之后的箭头表达式，可以省略break,防止产生产生意外贯穿问题 ,可以存在多个匹配值相同逻辑
                System.out.println("B");
                System.out.println("new type");
            }
        }
    }


    /*作为变量*/
    public static void doField() {
        String[] args = new String[]{"A", "B"};
        String type = args[0];
        String result = switch (type) {
            case "A":
                System.out.println("A");
                //yield "A";
            case "B":
                System.out.println("B");
                yield "AB";  // yield 关键字使用进行返回值
            default:
                yield "default";
        };
        System.out.println(result);

        String typeNew = args[1];
        String resultNew = switch (typeNew) {
            case "A" -> "A";
            case "B", "C" -> { // 12预览版 ，17之后的箭头表达式，可以省略break,防止产生产生意外贯穿问题 ,可以存在多个匹配值相同逻辑
                System.out.println("B");
                System.out.println("new type");
                yield "C"; //  yield 关键字使用进行返回值
            }
            default -> {
                yield "default";
            }
        };
        System.out.println(resultNew);
    }


    public static void doclass(Animal animal) {
        // switch 针对普通类的判断
        switch (animal) {
            case Cat cat:
                System.out.println("catL" + cat);
                break;
            case Dog dog:
                System.out.println("dog:" + dog);
                break;
            default:
                throw new IllegalStateException("Unexpected value: ");
        }
    }


    class Animal {

    }

    class Cat extends Animal {

    }

    class Dog extends Animal {

    }

    class Bird extends Animal {


    }

}
