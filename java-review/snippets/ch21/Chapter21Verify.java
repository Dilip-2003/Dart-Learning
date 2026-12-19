import java.util.*;

class Student {
    final String name;
    Student(String name) { this.name = name; }
}

class College {
    private final List<Student> students;
    College(List<Student> students) {
        this.students = List.copyOf(students); // defensive copy of list structure
    }
    int size() { return students.size(); }
}

class Engine {
    private final int hp;
    Engine(int hp) { this.hp = hp; }
    void start() { System.out.println("Engine started (" + hp + " hp)"); }
}

class Car {
    private final Engine engine;
    Car(int hp) { this.engine = new Engine(hp); }
    void drive() { engine.start(); }
}

class InstrumentedHashSet<E> extends HashSet<E> {
    private int addCount = 0;

    @Override
    public boolean add(E e) {
        addCount++;
        return super.add(e);
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        addCount += c.size();
        return super.addAll(c); // HashSet.addAll internally calls add()!
    }

    int getAddCount() { return addCount; }
}

class InstrumentedSet<E> {
    private final Set<E> inner;
    private int addCount = 0;

    InstrumentedSet(Set<E> inner) { this.inner = inner; }

    public boolean add(E e) {
        addCount++;
        return inner.add(e);
    }

    public boolean addAll(Collection<? extends E> c) {
        addCount += c.size();
        return inner.addAll(c); // Calls inner directly; no double-counting
    }

    int getAddCount() { return addCount; }
}

public class Chapter21Verify {
    public static void main(String[] args) {
        System.out.println("=== Aggregation Defensive Copy ===");
        List<Student> roster = new ArrayList<>(List.of(new Student("Asha"), new Student("Ravi")));
        College college = new College(roster);
        roster.clear(); // Mutating caller list does not affect College
        System.out.println("college.size() = " + college.size() + ", roster.size() = " + roster.size());

        System.out.println("=== Composition ===");
        new Car(150).drive();

        System.out.println("=== Fragile Base Class ===");
        InstrumentedHashSet<String> broken = new InstrumentedHashSet<>();
        broken.addAll(List.of("A", "B", "C"));
        System.out.println("InstrumentedHashSet count = " + broken.getAddCount());

        InstrumentedSet<String> fixed = new InstrumentedSet<>(new HashSet<>());
        fixed.addAll(List.of("A", "B", "C"));
        System.out.println("InstrumentedSet count = " + fixed.getAddCount());
    }
}
