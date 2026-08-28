package com.snpsu.strings;

public class StringbufferExample {
    public static void main(String[] args) {
        StringBuffer sbf = new StringBuffer("hello");
        sbf.append("world!");
        System.out.println(sbf + " ");
        sbf.reverse();
        System.out.println(sbf);
        sbf.insert(4, "HAMSA");
        System.out.println(sbf);
        sbf.replace(5 , 6  , "W");
        System.out.println(sbf);
    }

}
