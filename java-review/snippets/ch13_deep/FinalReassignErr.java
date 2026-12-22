public class FinalReassignErr {
    public static void main(String[] args) {
        final int LIMIT = 100;
        LIMIT = 200; // ILLEGAL: cannot reassign final primitive
    }
}
