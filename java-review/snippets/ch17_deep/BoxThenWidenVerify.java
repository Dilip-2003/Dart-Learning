public class BoxThenWidenVerify {
    static String acceptNumber(Number n) { return "Boxed Integer widened to Number: " + n; }
    static String acceptObject(Object o) { return "Boxed Integer widened to Object: " + o; }
    public static void main(String[] args) {
        System.out.println(acceptNumber(5)); // int -> Integer -> Number (LEGAL!)
        System.out.println(acceptObject(5)); // int -> Integer -> Object (LEGAL!)
    }
}
