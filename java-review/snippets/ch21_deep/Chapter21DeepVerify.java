import java.math.BigDecimal;
import java.util.*;

public class Chapter21DeepVerify {

    // 1. DEPENDENCY (USES-A): transient method parameter, no field stored
    static class ReceiptPrinter {
        String print(String orderId, BigDecimal total) {
            return "Printed Receipt [" + orderId + ": INR " + total + "]";
        }
    }
    static class CheckoutService {
        String completeOrder(String orderId, BigDecimal total, ReceiptPrinter printer) {
            return printer.print(orderId, total); // used only inside this method
        }
    }

    // 2. ASSOCIATION (HAS-A): 1-to-1, 1-to-Many, Many-to-Many
    static class Passport {
        final String number;
        Passport(String number) { this.number = number; }
    }
    static class Citizen {
        final String name;
        final Passport passport; // 1-to-1 Association
        Citizen(String name, Passport passport) { this.name = name; this.passport = passport; }
    }
    static class Course {
        final String code;
        Course(String code) { this.code = code; }
    }
    static class EnrolledStudent {
        final String name;
        private final List<Course> courses = new ArrayList<>(); // 1-to-Many / Many-to-Many link
        EnrolledStudent(String name) { this.name = name; }
        void enroll(Course c) { courses.add(c); }
        List<Course> getCourses() { return List.copyOf(courses); }
    }

    // 3. AGGREGATION + DEFENSIVE COPY PROOF (mirrors Lecture 21 Demo vs Demo2)
    static class MutableCollege {
        String name;
        String address;
        MutableCollege(String name, String address) {
            this.name = name;
            this.address = address;
        }
    }
    static final class LeakyStudent {
        private final String name;
        private final MutableCollege college;
        LeakyStudent(String name, MutableCollege college) {
            this.name = name;
            this.college = college; // stores caller's reference directly (LEAK!)
        }
        MutableCollege getCollege() { return college; } // exposes internal reference (LEAK!)
        String getName() { return name; }
    }
    static final class SafeStudent {
        private final String name;
        private final MutableCollege college;
        SafeStudent(String name, MutableCollege college) {
            this.name = name;
            this.college = new MutableCollege(college.name, college.address); // copy in ctor
        }
        MutableCollege getCollege() {
            return new MutableCollege(college.name, college.address); // copy in getter
        }
        String getName() { return name; }
    }

    // 4. AGGREGATION WITH LIST (fixes Ch 14 defensive-copy consistency)
    static class RosterCollege {
        private final List<EnrolledStudent> students;
        RosterCollege(List<EnrolledStudent> students) {
            this.students = List.copyOf(students); // unmodifiable shallow copy
        }
        int size() { return students.size(); }
    }

    // 5. COMPOSITION (Strong HAS-A: exclusive lifecycle ownership)
    static class Engine {
        private final int horsepower;
        private Engine(int horsepower) { this.horsepower = horsepower; }
        String start() { return horsepower + "HP engine ignited"; }
    }
    static class Car {
        private final String model;
        private final Engine engine; // created inside Car, never returned externally
        Car(String model, int horsepower) {
            this.model = model;
            this.engine = new Engine(horsepower);
        }
        String drive() { return model + ": " + engine.start(); }
    }

    // 6. FRAGILE BASE CLASS (Before: broken inheritance vs After: forwarding wrapper)
    static class InstrumentedHashSet<E> extends HashSet<E> {
        private int addCount = 0;
        @Override public boolean add(E e) {
            addCount++;
            return super.add(e);
        }
        @Override public boolean addAll(Collection<? extends E> c) {
            addCount += c.size();
            return super.addAll(c); // HashSet.addAll() internally calls add() -> DOUBLE COUNT!
        }
        int getAddCount() { return addCount; }
    }
    static class InstrumentedSet<E> {
        private final Set<E> inner;
        private int addCount = 0;
        InstrumentedSet(Set<E> inner) { this.inner = Objects.requireNonNull(inner); }
        boolean add(E e) {
            addCount++;
            return inner.add(e);
        }
        boolean addAll(Collection<? extends E> c) {
            addCount += c.size();
            return inner.addAll(c); // delegates directly -> NO double count!
        }
        int getAddCount() { return addCount; }
        int size() { return inner.size(); }
    }

    // 7. LEGACY Stack extends Vector LIFO violation vs ArrayDeque
    public static void main(String[] args) {
        System.out.println("=== 1. Dependency (USES-A) ===");
        System.out.println(new CheckoutService().completeOrder("ORD-11", new BigDecimal("799.00"), new ReceiptPrinter()));

        System.out.println("=== 2. Association (1:1 & M:N) ===");
        Citizen cit = new Citizen("Meera", new Passport("P-90123"));
        System.out.println("Citizen=" + cit.name + ", Passport=" + cit.passport.number);
        EnrolledStudent es = new EnrolledStudent("Aarav");
        es.enroll(new Course("CS101"));
        es.enroll(new Course("CS202"));
        System.out.println("Student=" + es.name + ", courses=" + es.getCourses().size());

        System.out.println("=== 3. Lecture 21 Defensive Copy Proof ===");
        MutableCollege col = new MutableCollege("IIT G", "Assam");
        LeakyStudent leaky = new LeakyStudent("Aditya", col);
        System.out.println("Leaky before=" + leaky.getCollege().name);
        leaky.getCollege().name = "IIT B";
        System.out.println("Leaky after =" + leaky.getCollege().name);

        MutableCollege col2 = new MutableCollege("IIT G", "Assam");
        SafeStudent safe = new SafeStudent("Aditya", col2);
        System.out.println("Safe before =" + safe.getCollege().name);
        safe.getCollege().name = "IIT B"; // mutates only the returned copy!
        col2.name = "NIT S";              // mutates only the caller's object!
        System.out.println("Safe after  =" + safe.getCollege().name);

        System.out.println("=== 4. List Defensive Copy in Aggregation ===");
        List<EnrolledStudent> roster = new ArrayList<>();
        roster.add(es);
        roster.add(new EnrolledStudent("Rohan"));
        RosterCollege rc = new RosterCollege(roster);
        roster.clear();
        System.out.println("RosterCollege.size=" + rc.size() + ", caller roster.size=" + roster.size());

        System.out.println("=== 5. Composition ===");
        Car car = new Car("Sedan", 150);
        System.out.println(car.drive());

        System.out.println("=== 6. Fragile Base Class ===");
        InstrumentedHashSet<String> broken = new InstrumentedHashSet<>();
        broken.addAll(List.of("A", "B", "C"));
        System.out.println("Broken InstrumentedHashSet addCount=" + broken.getAddCount() + ", size=" + broken.size());

        InstrumentedSet<String> fixed = new InstrumentedSet<>(new HashSet<>());
        fixed.addAll(List.of("A", "B", "C"));
        System.out.println("Fixed  InstrumentedSet     addCount=" + fixed.getAddCount() + ", size=" + fixed.size());

        System.out.println("=== 7. Stack extends Vector LIFO Violation ===");
        Stack<String> legacy = new Stack<>();
        legacy.push("First");
        legacy.push("Second");
        legacy.add(0, "INTRUDER"); // breaks LIFO because Stack extends Vector!
        System.out.println("Legacy Stack=" + legacy + ", pop=" + legacy.pop());
    }
}
