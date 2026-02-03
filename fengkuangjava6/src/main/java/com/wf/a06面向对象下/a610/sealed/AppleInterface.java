package com.wf.a06面向对象下.a610.sealed;

public sealed interface AppleInterface extends FutureInterface permits AppleInterfaceSub {
}

final class AppleInterfaceSub implements AppleInterface{

}