package com.snpsu.oops.polymorphism.complietime;

public class Addition {
    float add(float a, float b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    int add(int a , int b){
        return a+b;
    }
}
class main{
    public static void main(String[] args) {
        Addition obj = new Addition();
        System.out.println(obj.add(1.4f, 2.5f));
        System.out.println(obj.add(2,5,7));
        System.out.println(obj.add(3,5));
    }
}
