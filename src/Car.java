public class Car {
    private final Engine engine; // Composition: Car owns Engine
    private Driver driver;       // Aggregation: Car uses Driver

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void move() {
        engine.start();
        String driverName = (driver != null) ? driver.getName() : "No driver";
        System.out.println("Car is moving. Driver: " + driverName);
    }
}