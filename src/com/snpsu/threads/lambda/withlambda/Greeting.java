package com.snpsu.threads.lambda.withlambda;

public interface Greeting {
    void sayHello();
}

class Demo{
    public static void main(String[] args) {
        Greeting g =()-> System.out.println("hello word");

    }
}
