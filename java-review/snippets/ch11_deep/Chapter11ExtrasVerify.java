import java.math.BigDecimal;
import java.lang.reflect.Constructor;

public class Chapter11ExtrasVerify {

    // 1. Instance field default values (all 8 primitives + String)
    static class DefaultsDemo {
        byte b;
        short s;
        int i;
        long l;
        float f;
        double d;
        char c;
        boolean bool;
        String name;
    }

    // 2. 5-level telescoping constructor chaining (matches Lecture 13 Demo3 progression)
    static class TelescopingStudent {
        String name;
        int age;
        int rollNumber;
        String college;

        TelescopingStudent() {
            this("Unknown");
            System.out.println("I am in first constructor");
        }

        TelescopingStudent(String name) {
            this(name, 0);
            System.out.println("I am in second constructor");
        }

        TelescopingStudent(String name, int age) {
            this(name, age, 0);
            System.out.println("I am in third constructor");
        }

        TelescopingStudent(String name, int age, int rollNumber) {
            this(name, age, rollNumber, "Unknown");
            System.out.println("I am in fourth constructor");
        }

        TelescopingStudent(String name, int age, int rollNumber, String college) {
            this.name = name;
            this.age = age;
            this.rollNumber = rollNumber;
            this.college = college;
            System.out.println("I am in fifth constructor");
        }

        @Override
        public String toString() {
            return "TelescopingStudent{name='" + name + "', age=" + age
                    + ", rollNumber=" + rollNumber + ", college='" + college + "'}";
        }
    }

    // 3. Reflection constructor invocation (4th runtime way)
    static class ReflectiveBox {
        final String label;
        ReflectiveBox(String label) {
            this.label = label;
        }
    }

    // 4. ALL 6 LEGAL USES OF `this`
    // Use 1: this.field (shadowing resolution)
    static class ShadowDemo {
        private int count;
        ShadowDemo(int count) {
            this.count = count; // distinguishes field from parameter
        }
        int getCount() { return this.count; }
    }

    // Use 2: this.method() (explicit current-object method call)
    static class InvoicePrinter {
        private final String id;
        InvoicePrinter(String id) { this.id = id; }
        void validate() { System.out.println("Validated invoice " + id); }
        void print() {
            this.validate(); // identical to validate(); makes receiver explicit
            System.out.println("Printed invoice " + id);
        }
    }

    // Use 3: this(...) (constructor delegation)
    static class Config {
        final String env;
        final int timeoutSec;
        Config() { this("PROD", 30); }
        Config(String env, int timeoutSec) {
            this.env = env;
            this.timeoutSec = timeoutSec;
        }
    }

    // Use 4: return this; (fluent method chaining)
    static class QueryBuilder {
        private String table = "";
        private String where = "";
        private int limit = 0;

        QueryBuilder from(String table) { this.table = table; return this; }
        QueryBuilder where(String where) { this.where = where; return this; }
        QueryBuilder limit(int limit) { this.limit = limit; return this; }
        String build() {
            return "SELECT * FROM " + table
                    + (where.isEmpty() ? "" : " WHERE " + where)
                    + (limit > 0 ? " LIMIT " + limit : "");
        }
    }

    // Use 5: Passing `this` as an argument to a method
    static class Registry {
        String lastRegistered = "";
        void register(Button b) { this.lastRegistered = b.label; }
    }
    static class Button {
        final String label;
        Button(String label) { this.label = label; }
        void attachTo(Registry r) { r.register(this); }
    }

    // Use 6: Passing `this` as an argument to another class's constructor
    static class AuditRecord {
        final String ownerSummary;
        AuditRecord(BankAccount account) {
            this.ownerSummary = "Audit[" + account.holder + ", bal=" + account.balance + "]";
        }
    }
    static class BankAccount {
        final String holder;
        final BigDecimal balance;
        final AuditRecord creationAudit;
        BankAccount(String holder, BigDecimal balance) {
            this.holder = holder;
            this.balance = balance;
            // All fields above are assigned BEFORE passing `this` out!
            this.creationAudit = new AuditRecord(this);
        }
    }

    // 5. Cross-class chaining: super(...)
    static class Person {
        final String name;
        Person(String name) {
            this.name = name;
            System.out.println("Person ctor: " + name);
        }
    }
    static class Employee extends Person {
        final int empId;
        Employee(String name, int empId) {
            super(name);
            this.empId = empId;
            System.out.println("Employee ctor: " + empId);
        }
    }

    // 6. Builder chaining pattern (with BigDecimal for money)
    static final class Order {
        private final String customer;
        private final BigDecimal amount;
        private final String coupon;

        private Order(Builder b) {
            this.customer = b.customer;
            this.amount = b.amount;
            this.coupon = b.coupon;
        }

        static class Builder {
            private String customer;
            private BigDecimal amount = BigDecimal.ZERO;
            private String coupon = "NONE";

            Builder customer(String customer) { this.customer = customer; return this; }
            Builder amount(BigDecimal amount) { this.amount = amount; return this; }
            Builder coupon(String coupon) { this.coupon = coupon; return this; }

            Order build() {
                if (customer == null || customer.isBlank()) {
                    throw new IllegalStateException("customer is required");
                }
                if (amount.compareTo(BigDecimal.ZERO) < 0) {
                    throw new IllegalStateException("amount cannot be negative");
                }
                return new Order(this);
            }
        }

        @Override
        public String toString() {
            return "Order{customer='" + customer + "', amount=" + amount + ", coupon='" + coupon + "'}";
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Instance Defaults ===");
        DefaultsDemo d = new DefaultsDemo();
        System.out.println("byte=" + d.b + ", short=" + d.s + ", int=" + d.i + ", long=" + d.l);
        System.out.println("float=" + d.f + ", double=" + d.d + ", charCode=" + (int) d.c + ", boolean=" + d.bool + ", String=" + d.name);

        System.out.println("=== 2. 5-Level Telescoping Chaining ===");
        TelescopingStudent ts = new TelescopingStudent();
        System.out.println(ts);

        System.out.println("=== 3. Reflection Constructor Call ===");
        Constructor<ReflectiveBox> ctor = ReflectiveBox.class.getDeclaredConstructor(String.class);
        ReflectiveBox rb = ctor.newInstance("Created via Reflection");
        System.out.println("ReflectiveBox.label=" + rb.label);

        System.out.println("=== 4. All 6 Uses of this ===");
        System.out.println("Use1 shadow count=" + new ShadowDemo(42).getCount());
        new InvoicePrinter("INV-901").print();
        Config cfg = new Config();
        System.out.println("Use3 config=" + cfg.env + ":" + cfg.timeoutSec);
        System.out.println("Use4 query=" + new QueryBuilder().from("orders").where("total > 500").limit(10).build());
        Registry reg = new Registry();
        new Button("Pay Now").attachTo(reg);
        System.out.println("Use5 registry=" + reg.lastRegistered);
        BankAccount acc = new BankAccount("Meera", new BigDecimal("1500.50"));
        System.out.println("Use6 audit=" + acc.creationAudit.ownerSummary);

        System.out.println("=== 5. Cross-Class super(...) Chaining ===");
        Employee emp = new Employee("Aarav", 204);
        System.out.println("Employee=" + emp.name + "#" + emp.empId);

        System.out.println("=== 6. Builder Chaining ===");
        Order ord = new Order.Builder()
                .customer("Rohan")
                .amount(new BigDecimal("2499.00"))
                .coupon("FESTIVE10")
                .build();
        System.out.println(ord);
    }
}
