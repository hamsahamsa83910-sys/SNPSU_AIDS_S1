package com.snpsu.oops.constructor.inheritance.multilevel;



public class Animal {
    void eat(){
        System.out.println("Eating... ");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Barking...");
    }
}
class puppy extends Animal{
    void cry(){
        System.out.println("crying....");
    }
}

class DriverCode{
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        puppy p=new puppy();
        a.eat();
        d.bark();
        p.cry();
    }
}