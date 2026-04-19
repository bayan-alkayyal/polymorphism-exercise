package org.example;

import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehicle> rentedVehicles = new ArrayList<>();
        boolean running = true ;


        Scanner input = new Scanner(System.in);
        System.out.println("========Vehicle rental system========");
        System.out.println("1- Rent a car");
        System.out.println("2- Rent a bike");
        System.out.println("3- Rent a truck");
        System.out.println("4- View rented vehicle");
        System.out.println("5- Exit");

        while (running) {
            System.out.println("Enter youre choice : ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    input.nextLine();
                    System.out.println("Enter car model : ");
                    String carModel = input.nextLine();
                    System.out.println("Enter rental days : ");
                    int days = input.nextInt();
                    Car car = new Car(carModel, days);
                    car.displyDetails();
                    rentedVehicles.add(car);
                    break;

                case 2:
                    input.nextLine();
                    System.out.println("Enter bike brand : ");
                    String bikeBrand = input.nextLine();
                    System.out.println("Enter rental hours : ");
                    int hours = input.nextInt();
                    Bike bike = new Bike(bikeBrand, hours);
                    bike.displyDetails();
                    rentedVehicles.add(bike);
                    break;

                case 3:
                    input.nextLine();
                    System.out.println("Enter trunk type : ");
                    String trunkType = input.nextLine();
                    System.out.println("Enter rental week : ");
                    int week = input.nextInt();
                    Truck truck = new Truck(trunkType, week);
                    truck.displyDetails();
                    rentedVehicles.add(truck);
                    break;

                case 4:
                    for (Vehicle a : rentedVehicles) {
                        a.displyDetails();
                    }
                    break;


                case 5:
                    System.out.println("Thank you for using the vehicle rental system !");
                    running = false ;


            }//switch

        }

    }
}