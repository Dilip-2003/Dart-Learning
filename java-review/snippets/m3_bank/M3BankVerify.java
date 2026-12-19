import java.util.*;

class NodeM3 { NodeM3 partner; }

class BoxM3 {
    int w;
    BoxM3() { this(10); System.out.println("2. No-arg"); }
    BoxM3(int w) { this.w = w; System.out.println("1. 1-arg: " + w); }
    BoxM3 setW(int w) { this.w = w; return this; }
}

class ParentInit {
    static { System.out.println("1. Parent static"); }
    {        System.out.println("3. Parent instance"); }
    ParentInit() { System.out.println("4. Parent ctor"); }
}
class ChildInit extends ParentInit {
    static { System.out.println("2. Child static"); }
    {        System.out.println("5. Child instance"); }
    ChildInit() { System.out.println("6. Child ctor"); }
}

class ConfigM3 {
    static { System.out.println("Config loaded"); }
    static final int MAX = 100;
    static final int SEED = (int) (Math.random() * 100);
}

class ParentTrap {
    ParentTrap() { show(); }
    void show() { System.out.println("Parent"); }
}
class ChildTrap extends ParentTrap {
    int x = 20;
    @Override void show() { System.out.println("Child x=" + x); }
}

interface A_M3 {
    default void log() { helper("A"); }
    private void helper(String s) { System.out.println(s); }
}
interface B_M3 {
    default void log() { System.out.println("B"); }
    static void info() { System.out.println("B.info"); }
}
class C_M3 implements A_M3, B_M3 {
    @Override public void log() { A_M3.super.log(); }
}

class SafeStack<T> {
    private final Deque<T> store = new ArrayDeque<>();
    public void push(T item) { store.push(item); }
    public T pop() { return store.pop(); }
}

public class M3BankVerify {
    public static void main(String[] args) {
        System.out.println("=== Q3 Box ===");
        BoxM3 b = new BoxM3().setW(25);
        System.out.println("b.w = " + b.w);

        System.out.println("=== Q8 Init Order ===");
        new ChildInit();

        System.out.println("=== Q9 Constant Folding ===");
        System.out.println("MAX=" + ConfigM3.MAX);
        System.out.println("SEED=" + ConfigM3.SEED);

        System.out.println("=== Q21 Interface Diamond ===");
        new C_M3().log();
        B_M3.info();

        System.out.println("=== Q24 SafeStack ===");
        SafeStack<Integer> st = new SafeStack<>();
        st.push(10);
        st.push(20);
        System.out.println("pop = " + st.pop());

        System.out.println("=== Q30 Ctor Override Trap ===");
        new ChildTrap();
    }
}
