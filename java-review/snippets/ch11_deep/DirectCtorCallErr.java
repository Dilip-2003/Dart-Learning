public class DirectCtorCallErr {
    DirectCtorCallErr() {}
    public static void main(String[] args) {
        DirectCtorCallErr obj = new DirectCtorCallErr();
        obj.DirectCtorCallErr(); // Illegal: cannot call constructor directly on an existing object
    }
}
