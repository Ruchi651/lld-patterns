package patterns.creational.factory.builder;

import patterns.creational.factory.builder.Car.CarBuilder;


public class Main {
   public static void main(String[] args){
       Car car = new CarBuilder()
                .setEngine("V8")
                .setSeats(7)
                .setWheels(4)
                .setColor("Red")
                .setNavigationSystem(true)
                .build();

      System.out.println("Car builder: "+car.toString());
   }

}
