public class Chapter16DeepVerify {

    // 1. SINGLE & MULTILEVEL & HIERARCHICAL INHERITANCE (mirrors Lecture 16 Demo3/Demo4/Demo5)
    static class Person {
        final String name;
        final int age;
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        String introduce() { return "Person{name='" + name + "', age=" + age + "}"; }
    }
    static class Student extends Person {
        final int rollNo;
        Student(String name, int age, int rollNo) {
            super(name, age);
            this.rollNo = rollNo;
        }
        @Override String introduce() { return super.introduce() + ", roll=" + rollNo; }
    }
    // Multilevel: Person -> Student -> EngineeringStudent
    static class EngineeringStudent extends Student {
        final String college;
        EngineeringStudent(String name, int age, int rollNo, String college) {
            super(name, age, rollNo);
            this.college = college;
        }
        @Override String introduce() { return super.introduce() + ", college=" + college; }
    }
    // Hierarchical: Person -> MedicalStudent (sibling of Student!)
    static class MedicalStudent extends Person {
        final String hospital;
        MedicalStudent(String name, int age, String hospital) {
            super(name, age);
            this.hospital = hospital;
        }
        @Override String introduce() { return super.introduce() + ", hospital=" + hospital; }
    }

    // 2. HYBRID INHERITANCE (Class hierarchy + Multiple Interfaces -> LEGAL in Java!)
    interface Chargeable { String charge(); }
    interface Navigable { String navigate(String dest); }
    static class Vehicle {
        final String brand;
        Vehicle(String brand) { this.brand = brand; }
        String start() { return brand + " powered on"; }
    }
    static class ElectricCar extends Vehicle implements Chargeable, Navigable {
        ElectricCar(String brand) { super(brand); }
        @Override public String charge() { return brand + " charging at 120kW"; }
        @Override public String navigate(String dest) { return brand + " routing to " + dest; }
    }

    // 3. super.field & field hiding trap (poor practice!)
    static class BaseAnimal {
        String label = "BaseAnimal.label";
    }
    static class Dog extends BaseAnimal {
        String label = "Dog.label"; // hides BaseAnimal.label
        String showBoth() { return "this.label=" + this.label + ", super.label=" + super.label; }
    }

    // 4. Parent constructor calls overridden method reading uninitialized child field!
    static class TrapParent {
        TrapParent() { printState(); } // dispatches to TrapChild BEFORE child field init!
        void printState() { System.out.println("Parent state"); }
    }
    static class TrapChild extends TrapParent {
        String role = "Engineer"; // NOT assigned yet when TrapParent() runs!
        @Override void printState() { System.out.println("TrapChild.role=" + role); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Single / Multilevel / Hierarchical ===");
        EngineeringStudent es = new EngineeringStudent("Aditya", 28, 101, "IIT Guwahati");
        MedicalStudent ms = new MedicalStudent("Meera", 24, "AIIMS");
        System.out.println(es.introduce());
        System.out.println(ms.introduce());

        System.out.println("=== 2. Hybrid Inheritance (Vehicle + Chargeable + Navigable) ===");
        ElectricCar ev = new ElectricCar("Tata EV");
        System.out.println(ev.start() + " | " + ev.charge() + " | " + ev.navigate("Pune"));

        System.out.println("=== 3. super.field vs this.field ===");
        Dog d = new Dog();
        BaseAnimal ref = d;
        System.out.println(d.showBoth() + " | ref.label=" + ref.label);

        System.out.println("=== 4. Constructor Calls Overridden Method Trap ===");
        new TrapChild();
    }
}
