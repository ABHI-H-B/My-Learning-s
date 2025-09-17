package OOPS;

abstract class Vehicle {
    abstract void accelerate();
    abstract void brake();

    void startEngine() {//Concrete method
        System.out.println("Engine started!");
    }
}
