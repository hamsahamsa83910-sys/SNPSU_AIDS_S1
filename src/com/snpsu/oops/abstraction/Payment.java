package com.snpsu.oops.abstraction;

public interface Payment {
    void pay();

    default void refund(){
        System.out.println("refund");
    }

}

class UPI implements Payment{
    public void pay(){
        System.out.println("Payment through UPI");
    }
}

class CreditCard implements Payment{
    public void pay(){
        System.out.println("Payment through CreadtCArd");}
}

class cash implements Payment{
    public void pay(){
        System.out.println("paying throgh UPI");
    }

}

class DriverCode{
    public static void main(String[] args) {
        Payment p= new UPI();
        p.pay();
        CreditCard cc = new CreditCard();
        cc.pay();
        cash ch = new cash();
        ch.pay();
    }
}