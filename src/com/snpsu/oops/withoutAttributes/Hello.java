package com.snpsu.oops.withoutAttributes;

public class Hello { // class
//    void printHello(){ // method
//        System.out.println("Hello");
//    }
//
//
//    }
//
//class driverCode {
//    public static void main(String[] args) {
//        Hello obj = new Hello(); // object
//        obj.printHello();


    static void printHello(){ // method
       System.out.println("Hello");
  }

    }

class driverCode {
    public static void main(String[] args) {
//       Hello obj = new Hello(); // object
        Hello.printHello();
    }
}