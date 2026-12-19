import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Chapter12Verify {
    static class Address {
        String city;
        Address(String city) { this.city = city; }
        Address(Address other) { this.city = other.city; }
    }

    static class Student {
        String name;
        Address addr;
        int[] marks;
        List<String> tags;

        Student(String name, Address addr, int[] marks, List<String> tags) {
            this.name = name; this.addr = addr; this.marks = marks; this.tags = tags;
        }

        Student(Student other) {
            this.name  = other.name;
            this.addr  = (other.addr == null) ? null : new Address(other.addr);
            this.marks = (other.marks == null) ? null : Arrays.copyOf(other.marks, other.marks.length);
            this.tags  = (other.tags == null) ? null : new ArrayList<>(other.tags);
        }
    }

    static void swapRefs(Student a, Student b) {
        Student tmp = a; a = b; b = tmp;
    }

    static void rename(Student s) {
        s.name = "Riya";
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aarav", new Address("Delhi"), new int[]{90, 95}, new ArrayList<>(List.of("Java")));
        Student s2 = new Student("Diya", new Address("Pune"), new int[]{85, 88}, new ArrayList<>(List.of("OOP")));
        swapRefs(s1, s2);
        System.out.println("after swapRefs: s1=" + s1.name + ", s2=" + s2.name);
        rename(s1);
        System.out.println("after rename: s1=" + s1.name);

        Student deep = new Student(s1);
        s1.addr.city = "Mumbai";
        s1.marks[0] = 0;
        s1.tags.add("AI");
        System.out.println("deep city=" + deep.addr.city + ", marks[0]=" + deep.marks[0] + ", tags=" + deep.tags);
    }
}
