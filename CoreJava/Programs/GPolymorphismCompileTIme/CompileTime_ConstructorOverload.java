package GPolymorphismCompileTIme;
class Student {

    String name;
    int age;
    String course;

    // Constructor 1 - No arguments
    Student() {
        name = "Unknown";
        age = 0;
        course = "Not Assigned";
    }

    // Constructor 2 - Two arguments
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        course = "Not Assigned";
    }

    // Constructor 3 - Three arguments
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
        System.out.println();
    }
}




public class CompileTime_ConstructorOverload { public static void main(String[] args) {

    Student s1 = new Student();
    Student s2 = new Student("Rahul", 22);
    Student s3 = new Student("Pranay", 23, "Java");

    s1.display();
    s2.display();
    s3.display();
}

}
