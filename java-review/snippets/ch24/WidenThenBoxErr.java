public class WidenThenBoxErr {
    static void takeLong(Long x) { System.out.println(x); }
    public static void main(String[] args) {
        takeLong(5);
    }
}
