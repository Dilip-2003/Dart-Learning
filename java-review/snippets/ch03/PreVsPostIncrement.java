public class PreVsPostIncrement {
    public static void main(String[] args) {
        int a = 5;
        int pre  = ++a;
        int post = a++;
        System.out.println("pre=" + pre + ", post=" + post + ", final a=" + a);

        int x = 10;
        int y = x++ + ++x;
        System.out.println("y=" + y + ", x=" + x);

        int i = 5;
        int r = i++ + ++i;
        System.out.println("r=" + r + ", i=" + i);
    }
}
