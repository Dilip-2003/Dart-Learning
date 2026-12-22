public class WidenThenBoxErr {
    static void takeLongObj(Long x) {}
    public static void main(String[] args) {
        takeLongObj(5); // ILLEGAL: int cannot widen to long AND THEN box to Long!
    }
}
