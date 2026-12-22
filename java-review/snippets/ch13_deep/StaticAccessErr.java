public class StaticAccessErr {
    int instanceCount = 5;
    static void show() {
        System.out.println(instanceCount); // ILLEGAL: no instance exists in static method
    }
    public static void main(String[] args) { show(); }
}
