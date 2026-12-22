public class DiamondDefaultErr {
    interface B { default void fun() {} }
    interface C { default void fun() {} }
    static class D implements B, C {} // ILLEGAL: unrelated defaults conflict!
}
