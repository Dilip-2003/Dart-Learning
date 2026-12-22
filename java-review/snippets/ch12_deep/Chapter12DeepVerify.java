public class Chapter12DeepVerify {
    static class Point {
        int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
        Point(Point other) { this.x = other.x; this.y = other.y; }
    }

    static class Address {
        String city;
        Address(String city) { this.city = city; }
        Address(Address other) { this.city = other.city; }
    }

    static class Employee {
        String name;
        Address address;
        Employee(String name, Address address) {
            this.name = name;
            this.address = address;
        }
        // Shallow copy constructor: shares Address reference!
        static Employee shallowCopy(Employee e) {
            return new Employee(e.name, e.address);
        }
        // Deep copy constructor: clones nested mutable Address!
        static Employee deepCopy(Employee e) {
            return new Employee(e.name, new Address(e.address));
        }
    }

    static void addTenPrimitive(int x, int y) {
        x += 10;
        y += 10;
    }

    static void addTenObjectField(Point p) {
        p.x += 10; // mutates Heap object through copied reference
        p.y += 10;
    }

    static void swapPoints(Point a, Point b) {
        Point tmp = a;
        a = b;     // swaps ONLY local Stack reference copies!
        b = tmp;
    }

    public static void main(String[] args) {
        // 1. Primitive pass-by-value (mirrors Lecture 14 Demo.java)
        int x = 4, y = 5;
        addTenPrimitive(x, y);
        System.out.println("Primitive after addTen: " + x + ", " + y);

        // 2. Reference pass-by-value: mutation visible, reassignment/swap NOT visible!
        Point p1 = new Point(4, 5);
        Point p2 = new Point(100, 200);
        addTenObjectField(p1);
        System.out.println("Point p1 after field mutation: " + p1.x + ", " + p1.y);
        swapPoints(p1, p2);
        System.out.println("After swapPoints: p1=(" + p1.x + "," + p1.y + "), p2=(" + p2.x + "," + p2.y + ")");

        // 3. Alias vs Shallow Copy vs Deep Copy
        Employee orig = new Employee("Aarav", new Address("Kolkata"));
        Employee alias = orig;
        Employee shallow = Employee.shallowCopy(orig);
        Employee deep = Employee.deepCopy(orig);

        alias.address.city = "Delhi";
        System.out.println("After alias edit: orig=" + orig.address.city + ", shallow=" + shallow.address.city + ", deep=" + deep.address.city);
        shallow.address.city = "Mumbai";
        System.out.println("After shallow edit: orig=" + orig.address.city + ", shallow=" + shallow.address.city + ", deep=" + deep.address.city);
        System.out.println("orig==alias? " + (orig == alias) + ", orig==shallow? " + (orig == shallow) + ", orig.address==shallow.address? " + (orig.address == shallow.address) + ", orig.address==deep.address? " + (orig.address == deep.address));
    }
}
