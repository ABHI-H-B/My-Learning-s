package OOPS;
class Vehicle2 {
    Vehicle2() {
        System.out.println("This is a Vehicle");
    }
}

class Car2 extends Vehicle2 {
    Car2() {
        System.out.println("This Vehicle is Car");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Car2 c=new Car2();
    }
}
