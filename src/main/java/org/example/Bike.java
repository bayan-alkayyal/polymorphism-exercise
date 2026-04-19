package org.example;

public class Bike implements Vehicle {
    private String brand ;
    private int hour ;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public double calculateRentalCost(){
        return hour * 10 ;
    }

    public void displyDetails(){
        System.out.println("Bike brand : " + getBrand());
        System.out.println("Hourly rental rate : 10$ ");
        System.out.println("Rental cost : " + calculateRentalCost());
    }




}
