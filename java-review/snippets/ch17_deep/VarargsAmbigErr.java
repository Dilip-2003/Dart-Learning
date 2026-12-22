public class VarargsAmbigErr {
    static void print(int... args) {}
    static void print(Integer... args) {}
    public static void main(String[] args) {
        print(1); // ILLEGAL: ambiguous varargs!
    }
}
