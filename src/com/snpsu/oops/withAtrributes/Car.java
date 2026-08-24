package com.snpsu.oops.withAtrributes;

public class Car {
    // attributes - instance variables
    String brand;
    int manuDate;

    Car(String brand, int manuDate) {
        this.brand = brand;
        this.manuDate = manuDate;
    }

        void printDetail () {
            System.out.println("Car brand :" + brand);
            System.out.println("Car Manu Date:" + manuDate);
        }


        public static void main (String[]args){
            Car c1 = new Car("BMW", 2000);
            Car c2 = new Car("Audi", 3000);

            c1.printDetail();
            c2.printDetail();

        }
    }

