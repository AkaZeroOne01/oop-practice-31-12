public class Student extends Person {
    private double gpa;

    public Student(String name, double gpa) {
        super(name);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating junk food.");
    }

    public void learn() {
        System.out.println(getName() + " is learning OOP (GPA: " + gpa + ").");
    }
}