public class Chapter13Verify {
    static class Config {
        static { System.out.println("Config loaded"); }
        static final int MAX = 100;
        static final int SEED = (int) (Math.random() * 100);
    }

    static class Parent {
        static { System.out.println("1. Parent static"); }
        { System.out.println("3. Parent instance"); }
        Parent() { System.out.println("4. Parent ctor"); }
    }

    static class Child extends Parent {
        static { System.out.println("2. Child static"); }
        { System.out.println("5. Child instance"); }
        Child() { System.out.println("6. Child ctor"); }
    }

    public static void main(String[] args) {
        System.out.println("MAX=" + Config.MAX);
        System.out.println("SEED=" + (Config.SEED >= 0));
        new Child();

        final int[] nums = {10, 20};
        nums[0] = 99;
        System.out.println("nums[0]=" + nums[0]);
    }
}
