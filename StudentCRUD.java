import java.util.*;

class Student {
    int id;
    String name;
    int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class StudentCRUD {
    static Map<Integer, Student> db = new HashMap<>();

    public static void create(Student s) {
        db.put(s.id, s);
        System.out.println("Student added successfully!");
    }

    public static void read() {
        db.values().forEach(s -> System.out.println(s.id + " " + s.name + " " + s.age));
    }

    public static void update(int id, String newName) {
        if (db.containsKey(id)) {
            db.get(id).name = newName;
            System.out.println("Updated successfully!");
        } else System.out.println("Student not found!");
    }

    public static void delete(int id) {
        db.remove(id);
        System.out.println("Deleted successfully!");
    }

    public static void main(String[] args) {
        create(new Student(1, "Abhishek", 21));
        create(new Student(2, "Riya", 22));
        System.out.println("All students:");
        read();
        update(1, "Abhi");
        delete(2);
        System.out.println("After update and delete:");
        read();
    }
}
