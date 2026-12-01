package HAbstract;

abstract class Employee {

    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Abstract method
    abstract void calculateSalary();

    // Concrete method
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }
}

class Developer extends Employee {

    Developer(String name, int id) {
        super(name, id);
    }

    @Override
    void calculateSalary() {
        System.out.println("Developer Salary: ₹60,000");
    }
}

class Manager extends Employee {

    Manager(String name, int id) {
        super(name, id);
    }

    @Override
    void calculateSalary() {
        System.out.println("Manager Salary: ₹90,000");
    }
}

public class AbstractExample {

    public static void main(String[] args) {

        Employee developer = new Developer("Rahul", 101);

        developer.displayDetails();
        developer.calculateSalary();

        System.out.println();

        Employee manager = new Manager("Priya", 102);

        manager.displayDetails();
        manager.calculateSalary();
    }
}

