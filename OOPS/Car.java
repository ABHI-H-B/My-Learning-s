package OOPS;

public class Car extends Vehicle {
    @Override
    void accelerate() {
        System.out.println("Car: Pressing gas pedal...");
    }
    
    @Override
    void brake() {
        System.out.println("Car: Applying brakes...");
    }

}
