public class ThisInStaticErr {
    int id = 101;
    static void show() {
        System.out.println(this.id); // Illegal: no current object exists inside a static method
    }
    public static void main(String[] args) {
        show();
    }
}
