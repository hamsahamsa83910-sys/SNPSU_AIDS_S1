package com.snpsu.collections;

public class WrapperclassDemo1 {
    public static void main(String[] args) {
        int x =10;
        Integer obj = new Integer(x); // manual boxing

        System.out.println("primitive val :" +x);
        System.out.println("object val :" + obj);
    }
}
