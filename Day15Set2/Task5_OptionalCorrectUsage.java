import java.util.Optional;

public class Task5_OptionalCorrectUsage {
    static class Student {
        String name;
        Student(String name) { this.name=name; }
        String getName() { return name; }
    }
    static Optional<Student> findStudent(int id) {
        if (id == 1) return Optional.of(new Student("Asha"));
        return Optional.empty();
    }
    public static void main(String[] args) {
        // Avoid Optional as a field or as a method parameter.
        // Avoid isPresent() followed by get().

        String first = findStudent(1).map(Student::getName).orElse("Not found");
        String second = findStudent(2).map(Student::getName).orElse("Not found");

        System.out.println("Student 1: " + first);
        System.out.println("Student 2: " + second);
    }
}
