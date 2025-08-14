package com.dev.objectclassdemo;

public class Car {

    private String company, carType;
    private double engineVersion;
    private int model;

    Car(String company) {
        this.company = company;
        System.out.println("company");
    }

    Car(String company, String carType) {
        this.company = company;
        this.carType = carType;
        System.out.println("comp and cartype");
    }

    Car(double engineVersion, String carType) {
        this.engineVersion = engineVersion;
        this.carType = carType;
        System.out.println("engine ver and cartype");
    }

    @Override
    public String toString() {
        return this.company + " " + this.carType + " " + this.model + " " + this.engineVersion;
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyata");
        Car c2 = new Car("Toyata", "Sedan");
        Car c3 = new Car(2019, "Sedan");

        System.out.println("----------------");
        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c3.toString());
    }
}
hashCode()