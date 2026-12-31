public class Main {
    public static void main(String[] args) {
        // Inheritance
        Student student = new Student("Mike", 3.77);
        student.eat();
        student.learn();

        System.out.println();

        // Composition & Aggregation
        Engine engine = new Engine();
        Driver driver = new Driver("Alex");
        Car car = new Car(engine);
        car.setDriver(driver);
        car.move();
    }
}