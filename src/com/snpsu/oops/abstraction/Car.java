package com.snpsu.oops.abstraction;

abstract class Car {
   abstract void start();

    void brake(){
        System.out.println("Car stops");
    }
}
class BMW extends Car{
    void start(){
        System.out.println("BMW starts with button");
    }
}

class TOYOTA extends Car{
    void start(){
        System.out.println("TOYOTA a starts with key");
    }
}
class main{
    public static void main(String[] args) {
        BMW b = new BMW();
        TOYOTA t = new TOYOTA();
        b.start();
        t.start();
        b.brake();
        t.brake();

    }
}
