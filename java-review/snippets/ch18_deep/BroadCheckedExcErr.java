import java.io.IOException;

public class BroadCheckedExcErr {
    static class Parent { void read() throws IOException {} }
    static class Child extends Parent {
        @Override void read() throws Exception {} // ILLEGAL: broader checked exception!
    }
}
