import java.io.*;
import java.util.*;

public class Chapter26ExtrasVerify {
    static class DeepCloneBox implements Cloneable {
        int[] nums;
        DeepCloneBox(int[] nums) { this.nums = Arrays.copyOf(nums, nums.length); }
        @Override protected DeepCloneBox clone() {
            try {
                DeepCloneBox copy = (DeepCloneBox) super.clone();
                copy.nums = Arrays.copyOf(this.nums, this.nums.length); // deep copy!
                return copy;
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }
    }

    static class Animal {}
    static class Dog extends Animal {}

    public static void main(String[] args) throws IOException {
        System.out.println("=== 1. BufferedReader Pipeline (byte -> char -> line) ===");
        ByteArrayInputStream fakeIn = new ByteArrayInputStream("Meera Nair\n".getBytes());
        BufferedReader br = new BufferedReader(new InputStreamReader(fakeIn));
        System.out.println("BufferedReader readLine = '" + br.readLine() + "'");

        System.out.println("=== 2. getClass() vs instanceof (mirrors Lecture 22 Demo2) ===");
        Animal a = new Animal();
        Animal d = new Dog();
        System.out.println("a.getClass()=" + a.getClass().getSimpleName()
                + ", d.getClass()=" + d.getClass().getSimpleName());
        System.out.println("a instanceof Dog=" + (a instanceof Dog)
                + ", d instanceof Animal=" + (d instanceof Animal));

        System.out.println("=== 3. Deep clone() Isolation ===");
        DeepCloneBox d1 = new DeepCloneBox(new int[]{10, 20});
        DeepCloneBox d2 = d1.clone();
        d2.nums[0] = 99;
        System.out.println("Deep clone d1.nums[0]=" + d1.nums[0] + ", d2.nums[0]=" + d2.nums[0]);
    }
}
