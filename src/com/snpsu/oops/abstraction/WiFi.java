package com.snpsu.oops.abstraction;

public interface WiFi {
    void connect();


}
class Laptop implements WiFi {
    public   void connect(){
        System.out.println("Loptop connected to WiFi");
    }
}
class phone implements WiFi{
    public void connect(){
        System.out.println("Phone connected to wifi");
    }
}
class main1{
    public static void main(String[] args) {
        Laptop l = new Laptop();
        phone p = new phone();
        l.connect();
        p.connect();

    }
}
