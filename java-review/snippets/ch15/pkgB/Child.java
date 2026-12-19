package pkgB;

import pkgA.Parent;

public class Child extends Parent {
    public void test() {
        System.out.println("this.secret = " + this.secret);
        Child c = new Child();
        System.out.println("c.secret = " + c.secret);
    }

    public static void main(String[] args) {
        new Child().test();
    }
}
