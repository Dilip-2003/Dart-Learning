public class Chapter11Verify {
    static class Student {
        String name;
        int rollNo;
        {
            System.out.println("instance-init");
        }

        Student() {
            this("Unnamed", 0);
            System.out.println("2. No-arg finished");
        }

        Student(String name, int rollNo) {
            this.name = name;
            this.rollNo = rollNo;
            System.out.println("1. 2-arg finished");
        }

        Student(Student other) {
            this(other.name, other.rollNo);
        }
    }

    static class Parent {
        Parent() { greet(); }
        void greet() { System.out.println("Parent"); }
    }

    static class Child extends Parent {
        String msg = "Hello";
        @Override void greet() { System.out.println("Child msg = " + msg); }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("--- copy ---");
        Student s2 = new Student(s1);
        System.out.println(s2.name + " #" + s2.rollNo);
        System.out.println("--- overridable-in-ctor trap ---");
        new Child();
    }
}
