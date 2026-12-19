class Parent {
    int x = 10;
    static void greet() {
        System.out.println("Parent static greet()");
    }
}

class Child extends Parent {
    int x = 20;
    static void greet() {
        System.out.println("Child static greet()");
    }
}

class Animal {}
class Dog extends Animal {}

public class Chapter17Verify {
    static void show(Object o) { System.out.println("Object"); }
    static void show(String s) { System.out.println("String"); }

    static void eat(Animal a) { System.out.println("eat(Animal)"); }
    static void eat(Dog d)    { System.out.println("eat(Dog)"); }

    static void num(int x)  { System.out.println("int: " + x); }
    static void num(long x) { System.out.println("long: " + x); }

    static void boxLong(Long x) { System.out.println("Long: " + x); }

    public static void main(String[] args) {
        System.out.println("=== OverloadTraps ===");
        show(null);
        Object obj = "Hello";
        show(obj);

        System.out.println("=== char / int / long ===");
        char ch = 'A';
        num(ch);
        num(5);
        num(5L);

        System.out.println("=== eat(Animal) vs eat(Dog) ===");
        Animal a = new Dog();
        eat(a);
        eat(new Dog());

        System.out.println("=== boxLong ===");
        boxLong(5L);

        System.out.println("=== MethodHiding & FieldHiding ===");
        Parent p = new Child();
        p.greet();
        Parent.greet();
        System.out.println("p.x = " + p.x);
        System.out.println("((Child) p).x = " + ((Child) p).x);
    }
}
