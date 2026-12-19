class Student {
    String name;
    int rollNo;

    void introduce() {
        System.out.println("Hi, I am " + name + " (Roll #" + rollNo + ")");
    }
}

public class ObjectAccessDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Aarav";
        s1.rollNo = 101;

        Student s2 = new Student();
        s2.name = "Diya";
        s2.rollNo = 102;

        Student s3 = s1;
        s3.rollNo = 999;

        s1.introduce();
        s2.introduce();
    }
}
