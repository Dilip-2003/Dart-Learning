class Animal {
    Animal adopt() { return this; }
    public void speak() { System.out.println("Animal sound"); }
}

class Dog extends Animal {
    @Override
    Dog adopt() { return this; }

    @Override
    public void speak() { System.out.println("Dog barks"); }

    void fetch() { System.out.println("Dog fetches ball"); }
}

class Cat extends Animal {
    @Override
    public void speak() { System.out.println("Cat meows"); }
}

class StudentBad {
    int id;
    StudentBad(int id) { this.id = id; }

    // Overload, NOT an override of Object.equals(Object)
    public boolean equals(StudentBad other) {
        return other != null && this.id == other.id;
    }
}

class BaseCtor {
    BaseCtor() { describe(); }
    void describe() { System.out.println("BaseCtor"); }
}

class SubCtor extends BaseCtor {
    String tag = "READY";
    final String constTag = "CONST_READY"; // compile-time constant inlined by javac
    @Override
    void describe() {
        System.out.println("SubCtor tag = " + tag + ", constTag = " + constTag);
    }
}

public class Chapter18Verify {
    public static void main(String[] args) {
        System.out.println("=== Covariant & Dynamic Dispatch ===");
        Animal a = new Dog();
        a.speak();
        Dog adopted = new Dog().adopt();
        adopted.speak();

        System.out.println("=== Pattern instanceof & ClassCastException ===");
        if (a instanceof Dog d) {
            d.fetch();
        }
        Animal c = new Cat();
        try {
            Dog bad = (Dog) c;
            System.out.println(bad);
        } catch (ClassCastException ex) {
            System.out.println("Caught: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== equals Overload Trap ===");
        Object s1 = new StudentBad(101);
        StudentBad s2 = new StudentBad(101);
        System.out.println("s1.equals(s2) [Object ref]: " + s1.equals(s2));
        System.out.println("s2.equals(s2) [StudentBad ref]: " + s2.equals(s2));

        System.out.println("=== Constructor Overridden Method Puzzle ===");
        new SubCtor();
    }
}
