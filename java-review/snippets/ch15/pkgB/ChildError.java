package pkgB;

import pkgA.Parent;

public class ChildError extends Parent {
    public void test() {
        Parent p = new Parent();
        System.out.println(p.secret);
    }
}
