public class FinalOverrideErr {
    static class Base { final void lock() {} }
    static class Sub extends Base {
        void lock() {} // ILLEGAL: cannot override final method
    }
}
