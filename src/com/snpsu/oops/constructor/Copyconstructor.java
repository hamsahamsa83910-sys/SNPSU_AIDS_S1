package com.snpsu.oops.constructor;

public class Copyconstructor {

    String name;
    int rollNo;

    // Normal constructor
    Copyconstructor(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Copy constructor
    Copyconstructor(Copyconstructor c1) {
        this.name = c1.name;
        this.rollNo = c1.rollNo;
    }

    public static void main(String[] args) {

        Copyconstructor c1 = new Copyconstructor("HAMSA", 38);

        Copyconstructor c2 = new Copyconstructor(c1);

        System.out.println(c1 == c2);

        c2.name = "David";

        System.out.println(c1.name);
        System.out.println(c2.name);
    }
}



