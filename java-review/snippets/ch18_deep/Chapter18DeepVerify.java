import java.io.IOException;
import java.io.FileNotFoundException;

public class Chapter18DeepVerify {

    static class Document {
        String read() throws IOException { return "Document.read()"; }
        Document copy() { return new Document(); }
    }
    static class PdfDocument extends Document {
        // Covariant return type (PdfDocument extends Document) + narrowed exception (FileNotFoundException extends IOException)!
        @Override String read() throws FileNotFoundException { return "PdfDocument.read()"; }
        @Override PdfDocument copy() { return new PdfDocument(); }
    }

    // Classic equals(Student) OVERLOAD vs equals(Object) OVERRIDE trap!
    static class BadStudent {
        final int id;
        BadStudent(int id) { this.id = id; }
        // BUG: overload, NOT override! Missing @Override hides the mistake!
        public boolean equals(BadStudent other) { return other != null && this.id == other.id; }
    }
    static class GoodStudent {
        final int id;
        GoodStudent(int id) { this.id = id; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof GoodStudent other)) return false;
            return this.id == other.id;
        }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }

    // Upcasting, Downcasting, ClassCastException & Java 16+ instanceof pattern matching
    static class Animal { String speak() { return "..."; } }
    static class Dog extends Animal {
        @Override String speak() { return "Woof"; }
        String fetch() { return "Fetched ball"; }
    }
    static class Cat extends Animal {
        @Override String speak() { return "Meow"; }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Covariant Return & Exception Narrowing ===");
        Document doc = new PdfDocument();
        System.out.println(doc.read() + " | copy type=" + doc.copy().getClass().getSimpleName());

        System.out.println("=== 2. equals(Student) Overload vs equals(Object) Override ===");
        Object b1 = new BadStudent(7);
        Object b2 = new BadStudent(7);
        System.out.println("BadStudent via Object ref:  " + b1.equals(b2)); // calls Object.equals! FALSE!
        BadStudent sb1 = new BadStudent(7);
        BadStudent sb2 = new BadStudent(7);
        System.out.println("BadStudent via Bad ref:     " + sb1.equals(sb2)); // calls overload! TRUE!
        Object g1 = new GoodStudent(7);
        Object g2 = new GoodStudent(7);
        System.out.println("GoodStudent via Object ref: " + g1.equals(g2)); // TRUE!

        System.out.println("=== 3. Upcast, Downcast, Pattern Matching & ClassCastException ===");
        Animal a = new Dog(); // implicit upcast
        System.out.println("Dynamic dispatch a.speak(): " + a.speak());
        if (a instanceof Dog dog) { // Java 16+ pattern matching instanceof
            System.out.println("Safe downcast: " + dog.fetch());
        }
        try {
            Cat wrong = (Cat) a; // compiles, fails at runtime!
            System.out.println(wrong.speak());
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: " + e.getMessage());
        }
    }
}
