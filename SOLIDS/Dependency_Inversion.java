
class Engine {
    public void start() {
        System.out.println("Engine started");
    }
}

class Car {
    Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Car is driving");
    }
}

// Main code or a framework
public class Dependency_Inversion {
    public static void main(String[] args) {
        Engine engine = new Engine();      // Dependency created outside
        Car car = new Car(engine);         
        car.drive();
    }
}
