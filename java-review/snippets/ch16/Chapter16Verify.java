class Animal {
    String name;
    String label = "Animal";

    Animal() {
        this.name = "Unknown";
    }

    Animal(String label) {
        this.label = label;
        System.out.println("1. Animal(String): " + label);
        System.out.println("   Animal identityHashCode = " + System.identityHashCode(this));
    }

    void eat() {
        System.out.println(name + " is eating");
    }

    void speak() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    String breed;
    String label = "Dog";

    Dog(String name) {
        super(name);
        System.out.println("2. Dog(String)");
        System.out.println("   Dog identityHashCode    = " + System.identityHashCode(this));
    }

    void bark() {
        System.out.println(name + " (" + breed + ") barks");
    }

    @Override
    void speak() {
        super.speak();
        System.out.println(super.label + " vs " + this.label);
    }
}

class InitBase {
    static { System.out.println("Init 1. Base static block"); }
    { System.out.println("Init 3. Base instance block"); }
    InitBase() { System.out.println("Init 4. Base constructor"); }
}

class InitChild extends InitBase {
    static { System.out.println("Init 2. Child static block"); }
    { System.out.println("Init 5. Child instance block"); }
    InitChild() { System.out.println("Init 6. Child constructor"); }
}

class TrapParent {
    TrapParent() {
        init();
    }
    void init() {
        System.out.println("TrapParent.init()");
    }
}

class TrapChild extends TrapParent {
    String role = "Admin";
    TrapChild() {
        super();
        System.out.println("TrapChild ctor: role = " + role);
    }
    @Override
    void init() {
        System.out.println("TrapChild.init(): role = " + role);
    }
}

public class Chapter16Verify {
    public static void main(String[] args) {
        System.out.println("=== SuperDemo ===");
        Dog d = new Dog("Bruno");
        d.name = "Bruno";
        d.breed = "Lab";
        d.eat();
        d.bark();
        d.speak();

        System.out.println("=== Full Init Order ===");
        new InitChild();

        System.out.println("=== Parent Ctor Overridden Method Trap ===");
        new TrapChild();
    }
}
