public class Task2 {
    public static void main(String[] args) {
        Engine engine = new CombustionEngine();
        Driver driver = new Human();
        Transport truck = new Transport(engine, driver);
        truck.deliver("Thatta", "Spare parts");

        Engine robotEngine = new ElectricEngine();
        Driver robotDriver = new Robot();
        Transport drone = new Transport(robotEngine, robotDriver);
        drone.deliver("Nawabshah", "Documents");
    }
}

class Transport {
    private Engine engine;
    private Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("Delivering '" + cargo + "' to " + destination);
        engine.move();
        driver.navigate();
        System.out.println("Delivery completed to " + destination + "\n");
    }
}

interface Engine {
    void move();
}

interface Driver {
    void navigate();
}

class CombustionEngine implements Engine {
    public void move() {
        System.out.println("Combustion engine: rumbling to life");
    }
}

class ElectricEngine implements Engine {
    public void move() {
        System.out.println("Electric engine: silently moving");
    }
}

class Human implements Driver {
    public void navigate() {
        System.out.println("Human driver: following GPS and traffic rules");
    }
}

class Robot implements Driver {
    public void navigate() {
        System.out.println("Robot driver: calculating optimal path autonomously");
    }
}
