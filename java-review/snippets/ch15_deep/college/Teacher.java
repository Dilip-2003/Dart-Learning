package college;

public class Teacher {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Same pkg public:          " + s.pubName);
        System.out.println("Same pkg protected:       " + s.protNote);
        System.out.println("Same pkg package-private: " + s.pkgNote);
        // s.privSecret -> compile error (private to Student!)
    }
}
