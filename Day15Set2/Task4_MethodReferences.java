import java.util.function.*;

public class Task4_MethodReferences {
    static class Student {
        String name;
        Student(String name) { this.name=name; }
        String getName() { return name; }
        public String toString() { return "Student: " + name; }
    }
    static class StudentFactory {
        Student create(String name) { return new Student(name); }
    }
    static double discount(double fee) { return fee * 0.90; }

    public static void main(String[] args) {
        Function<Double,Double> staticMethod = Task4_MethodReferences::discount;

        StudentFactory factory = new StudentFactory();
        Function<String,Student> boundInstance = factory::create;

        Function<Student,String> unboundInstance = Student::getName;

        Function<String,Student> constructor = Student::new;

        Student first = boundInstance.apply("Asha");
        Student second = constructor.apply("Ravi");

        System.out.println("Static reference: " + staticMethod.apply(1000.0));
        System.out.println("Bound instance: " + first);
        System.out.println("Unbound instance: " + unboundInstance.apply(first));
        System.out.println("Constructor reference: " + second);
    }
}
