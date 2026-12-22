package app;

public class ProtTrapErr extends college.Student {
    public static void main(String[] args) {
        college.Student parentRef = new college.Student();
        System.out.println(parentRef.protNote); // ILLEGAL cross-package protected access!
    }
}
