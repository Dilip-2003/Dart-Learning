public class FirstProgram {
    public static void main(String[] args) {
        System.out.println("Hello, Java World!");
        if (args.length > 0) {
            System.out.println("First CLI arg: " + args[0]);
        }
    }
}
