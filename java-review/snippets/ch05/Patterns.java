public class Patterns {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++)     System.out.print("* ");
            System.out.println();
        }

        int num = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ + " ");
            }
            System.out.println();
        }

        for (int row = 0; row < n; row++) {
            for (int s = 0; s < n - row - 1; s++) System.out.print(" ");
            int val = 1;
            for (int col = 0; col <= row; col++) {
                System.out.print(val + " ");
                val = val * (row - col) / (col + 1);
            }
            System.out.println();
        }
    }
}
