public class FinalExtendErr {
    final static class SealedUtil {}
    static class Child extends SealedUtil {} // ILLEGAL: cannot inherit from final class
}
