import java.util.Arrays;
import java.util.Comparator;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class GradeRanking {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Rahul", 85),
            new Student("Aman", 92),
            new Student("Rohit", 78)
        };

        Arrays.sort(students,
            Comparator.comparingInt((Student s) -> s.marks).reversed());

        for (Student s : students) {
            System.out.println(s.name + " - " + s.marks);
        }
    }
}
