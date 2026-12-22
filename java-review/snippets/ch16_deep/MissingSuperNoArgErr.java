public class MissingSuperNoArgErr {
    static class Parent { Parent(int x) {} }
    static class Child extends Parent {} // ILLEGAL: implicit super() fails
}
