public class InstantiateAbstractErr {
    abstract static class Shape { abstract int area(); }
    public static void main(String[] args) {
        new Shape(); // ILLEGAL: cannot instantiate abstract class
    }
}
