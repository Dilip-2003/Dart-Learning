public class LoopsOverview {
    public static void main(String[] args) {
        int count = 3;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();

        int choice = 0;
        do {
            System.out.println("Menu shown at least once");
        } while (choice != 0);

        int[] nums = {10, 20, 30};
        for (int val : nums) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
