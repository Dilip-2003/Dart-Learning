import java.util.*;

class KeyNoHash {
    final int id;
    KeyNoHash(int id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KeyNoHash k)) return false;
        return this.id == k.id;
    }
    // hashCode NOT overridden!
}

class KeyGood {
    final int id;
    KeyGood(int id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KeyGood k)) return false;
        return this.id == k.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

class StudentOverload {
    final int id;
    StudentOverload(int id) { this.id = id; }
    // Overload, NOT override of Object.equals(Object)
    public boolean equals(StudentOverload other) {
        return other != null && this.id == other.id;
    }
}

class ShallowCloneBox implements Cloneable {
    int[] nums;
    ShallowCloneBox(int[] nums) { this.nums = nums; }

    @Override
    protected ShallowCloneBox clone() {
        try {
            return (ShallowCloneBox) super.clone(); // shallow copy!
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}

class CopyCtorBox {
    final int[] nums;
    CopyCtorBox(int[] nums) { this.nums = Arrays.copyOf(nums, nums.length); }
    CopyCtorBox(CopyCtorBox other) { this.nums = Arrays.copyOf(other.nums, other.nums.length); }
}

public class Chapter26Verify {
    public static void main(String[] args) {
        System.out.println("=== Scanner nextInt + nextLine pitfall ===");
        Scanner scBad = new Scanner("21\nAsha Rao\n");
        int ageBad = scBad.nextInt();
        String nameBad = scBad.nextLine(); // reads leftover "" before '\n'!
        System.out.println("Bad: age=" + ageBad + ", name='" + nameBad + "'");

        Scanner scGood = new Scanner("21\nAsha Rao\n");
        int ageGood = Integer.parseInt(scGood.nextLine().trim());
        String nameGood = scGood.nextLine();
        System.out.println("Good: age=" + ageGood + ", name='" + nameGood + "'");

        System.out.println("=== HashMap/HashSet without hashCode ===");
        Map<KeyNoHash, String> badMap = new HashMap<>();
        badMap.put(new KeyNoHash(1), "One");
        System.out.println("badMap.get(new KeyNoHash(1)) = " + badMap.get(new KeyNoHash(1)));

        Map<KeyGood, String> goodMap = new HashMap<>();
        goodMap.put(new KeyGood(1), "One");
        System.out.println("goodMap.get(new KeyGood(1)) = " + goodMap.get(new KeyGood(1)));

        System.out.println("=== equals(Student) overload trap ===");
        Object s1 = new StudentOverload(7);
        StudentOverload s2 = new StudentOverload(7);
        StudentOverload s3 = new StudentOverload(7);
        System.out.println("Object ref equals (s1.equals(s3)): " + s1.equals(s3));
        System.out.println("Student ref equals (s2.equals(s3)): " + s2.equals(s3));

        System.out.println("=== Shallow clone() vs Copy Constructor ===");
        ShallowCloneBox b1 = new ShallowCloneBox(new int[]{10, 20});
        ShallowCloneBox b2 = b1.clone();
        b2.nums[0] = 99;
        System.out.println("Shallow b1.nums[0] = " + b1.nums[0]);

        CopyCtorBox c1 = new CopyCtorBox(new int[]{10, 20});
        CopyCtorBox c2 = new CopyCtorBox(c1);
        c2.nums[0] = 99;
        System.out.println("CopyCtor c1.nums[0] = " + c1.nums[0]);
    }
}
