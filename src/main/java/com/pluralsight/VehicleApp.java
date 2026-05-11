package com.pluralsight;

public class VehicleApp {
    public static void main(String[] args) {

        Moped slowRide = new Moped();
        slowRide.setColor("red");
        slowRide.setFuelCapacity(5);

        Car car = new Car();
        car.setColor("Yellow");
        car.setFuelCapacity(8);

        Hovercraft hover = new Hovercraft();
        hover.setColor("Black");
        hover.setFuelCapacity(5);

    }
}
