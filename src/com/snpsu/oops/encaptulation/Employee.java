package com.snpsu.oops.encaptulation;

public class Employee {
    private String empName;
    private int empId;

    Employee(String empName, int empId) {
        this.empName = empName;
        this.empId = empId;
    }

    String getEmpName() {
        return empName;
    }

    int getEmpId() {
        return empId;
    }

    void setEmpName(String empName){
        this.empName = empName;

    }
    void setEmpId(int eid){
        this.empId = eid;
    }

    void printDetails() {
        System.out.println("Employee name :" + this.empName);
        System.out.println("Employee Id :" + this.empId);
    }
}
    class driver {
        public static void main(String[] args) {
            Employee emp1  = new Employee("Hamsa" , 1002);
            emp1.setEmpName("Hello");
            System.out.println(emp1.getEmpName());
            emp1.setEmpId(101);
            emp1.printDetails();

        }
    }




