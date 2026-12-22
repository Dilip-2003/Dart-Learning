public class MultiClassExtendErr {
    static class A { void f() {} }
    static class B { void f() {} }
    static class C extends A, B {} // ILLEGAL: multiple class inheritance
}
