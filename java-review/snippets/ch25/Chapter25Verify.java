public class Chapter25Verify {
    private final String outerName = "OuterHost";

    static class StaticNested {
        String label() { return "StaticNested (no outer ref)"; }
    }

    class MemberInner {
        String readOuter() {
            return "MemberInner -> " + Chapter25Verify.this.outerName;
        }
    }

    void runLocalAndAnonymous() {
        int factor = 10; // effectively final (never reassigned)

        class LocalAdder {
            int add(int x) { return x + factor; }
        }
        System.out.println("LocalAdder(5) = " + new LocalAdder().add(5));

        Runnable anon = new Runnable() {
            @Override
            public void run() {
                System.out.println("anon this class = " + this.getClass().getSimpleName());
                System.out.println("anon this is anonymous? " + this.getClass().isAnonymousClass());
                System.out.println("anon outerName = " + outerName);
            }
        };
        anon.run();

        Runnable lambda = () -> {
            System.out.println("lambda this class = " + this.getClass().getSimpleName());
            System.out.println("lambda factor = " + factor);
        };
        lambda.run();
    }

    public static void main(String[] args) {
        StaticNested sn = new Chapter25Verify.StaticNested();
        System.out.println(sn.label());

        Chapter25Verify outer = new Chapter25Verify();
        MemberInner mi = outer.new MemberInner();
        System.out.println(mi.readOuter());

        outer.runLocalAndAnonymous();
    }
}
