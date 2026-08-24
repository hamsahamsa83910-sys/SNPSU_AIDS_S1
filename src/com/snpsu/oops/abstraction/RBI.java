package com.snpsu.oops.abstraction;

public abstract class RBI {

    abstract int ROI();

    void welcomeMessages() {
        System.out.println("Welcome");
    }

    static void termsandConditions() {
        System.out.println("Some terms and conditions");
    }
}

class HDFC extends RBI {

    @Override
    int ROI() {
        return 5;
    }

    @Override
    void welcomeMessages() {
        System.out.println("Welcome to HDFC");
    }
}

class SBI extends RBI {

    @Override
    int ROI() {
        return 6;
    }
}

class main3 {

    public static void main(String[] args) {

        HDFC h = new HDFC();
        SBI s = new SBI();

        System.out.println(h.ROI());
        System.out.println(s.ROI());

        h.welcomeMessages();
        s.welcomeMessages();

        RBI.termsandConditions();
    }
}