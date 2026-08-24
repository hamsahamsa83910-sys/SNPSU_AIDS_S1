package com.snpsu.oops.polymorphism.runtime;

public class Mom {

        void cook(){
            System.out.println("Indian");
        }
    }
    class daughter extends Mom{
        void cook(){
            System.out.println("Chinese");
        }
    }
class main{
    public static void main(String[] args) {
        Mom m = new Mom();
        daughter d = new daughter();
        d.cook();
        m.cook();
    }
}
