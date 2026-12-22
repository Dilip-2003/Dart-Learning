import college.*;
import school.*;

public class AmbiguousImportErr {
    public static void main(String[] args) {
        Student s = new Student(); // ILLEGAL: matches both college.Student and school.Student
    }
}
