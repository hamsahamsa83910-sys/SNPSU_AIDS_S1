package com.snpsu.oops.constructor.inheritance.hierrachial;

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
class Cat extends Animal{
        void meaow(){
            System.out.println("Meowing....");
        }
}
class main{
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        Cat c = new Cat();
        a.eat();
        d.bark();
        c.meaow();
    }
}
