public class LocalFinalErr {
    public static void main(String[] args) {
        int y = 5;
        y++;
        class Local {
            void say() { System.out.println(y); }
        }
        new Local().say();
    }
}
