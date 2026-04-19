package org.example;

public class Truck implements Vehicle{
    private String type ;
    private int week ;

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public double calculateRentalCost(){
        return week * 500 ;
    }

    public void displyDetails(){
        System.out.println("Truck type : " + getType());
        System.out.println("Weekly rental rate : 500$ ");
        System.out.println("Rental cost : " + calculateRentalCost());
    }

}
