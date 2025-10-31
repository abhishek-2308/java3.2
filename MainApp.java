class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name);
    }
}

class College {
    private Student student;

    // Constructor injection
    public College(Student student) {
        this.student = student;
    }

    public void display() {
        student.displayInfo();
    }
}

public class MainApp {
    public static void main(String[] args) {
        // Manual "dependency injection"
        Student s = new Student("Abhishek Chaturvedi");
        College c = new College(s);
        c.display();
    }
}
