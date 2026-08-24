package com.snpsu.oops.constructor.inheritance.superkey;

public class person {
    String Fname;
    String Lname;
    person(String Fname, String Lname){
        this.Fname = Fname;
        this.Lname = Lname;

    }
    void print(){
        System.out.println(Fname + " " + Lname);
    }
}
class Student extends person{
    int rollNo;

    Student(String Fname, String Lname, int rollNo){
        super(Fname , Lname);
        this.rollNo = rollNo;
    }
    void print1(){
        System.out.println(Fname + " " + Lname + " " + rollNo);
    }
}
class Drivercode{
    public static void main(String[] args) {
        person p=new person("chai","hello");
        Student s1 = new Student("hamsa", "jagadish" , 101);
        s1.print1();
        s1.print();
//        System.out.println("First name :" + s1.Fname);
//        System.out.println("Last name :" + s1.Lname);
//        System.out.println("Roll No : " + s1.rollNo);

}

}