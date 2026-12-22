import java.util.*;

public class Chapter21ExtrasVerify {

    // 1. Association: 1-to-Many (Department -> Employees)
    static class Employee {
        final String name;
        Employee(String name) { this.name = name; }
    }
    static class Department {
        final String title;
        private final List<Employee> employees = new ArrayList<>();
        Department(String title) { this.title = title; }
        void addEmployee(Employee e) { employees.add(Objects.requireNonNull(e)); }
        List<Employee> getEmployees() { return List.copyOf(employees); }
    }

    // 2. Association: Bidirectional Many-to-Many (BiStudent <-> BiCourse)
    static class BiCourse {
        final String code;
        private final Set<BiStudent> students = new LinkedHashSet<>();
        BiCourse(String code) { this.code = code; }
        void linkStudent(BiStudent s) { students.add(s); }
        Set<BiStudent> getStudents() { return Collections.unmodifiableSet(students); }
    }
    static class BiStudent {
        final String name;
        private final Set<BiCourse> courses = new LinkedHashSet<>();
        BiStudent(String name) { this.name = name; }
        void enroll(BiCourse c) {
            Objects.requireNonNull(c);
            if (courses.add(c)) {   // guards against duplicate work / infinite loops
                c.linkStudent(this); // keeps both directions synchronized
            }
        }
        Set<BiCourse> getCourses() { return Collections.unmodifiableSet(courses); }
    }

    // 3. Effective Java Item 18: Reusable ForwardingSet<E> implementing Set<E>
    static class ForwardingSet<E> implements Set<E> {
        private final Set<E> s;
        ForwardingSet(Set<E> s) { this.s = Objects.requireNonNull(s); }
        @Override public void clear()                          { s.clear(); }
        @Override public boolean contains(Object o)            { return s.contains(o); }
        @Override public boolean isEmpty()                     { return s.isEmpty(); }
        @Override public int size()                            { return s.size(); }
        @Override public Iterator<E> iterator()                { return s.iterator(); }
        @Override public boolean add(E e)                      { return s.add(e); }
        @Override public boolean remove(Object o)              { return s.remove(o); }
        @Override public boolean containsAll(Collection<?> c)  { return s.containsAll(c); }
        @Override public boolean addAll(Collection<? extends E> c)    { return s.addAll(c); }
        @Override public boolean removeAll(Collection<?> c)    { return s.removeAll(c); }
        @Override public boolean retainAll(Collection<?> c)    { return s.retainAll(c); }
        @Override public Object[] toArray()                    { return s.toArray(); }
        @Override public <T> T[] toArray(T[] a)                { return s.toArray(a); }
        @Override public boolean equals(Object o)              { return s.equals(o); }
        @Override public int hashCode()                        { return s.hashCode(); }
        @Override public String toString()                     { return s.toString(); }
    }

    static class InstrumentedForwardingSet<E> extends ForwardingSet<E> {
        private int addCount = 0;
        InstrumentedForwardingSet(Set<E> s) { super(s); }
        @Override public boolean add(E e) {
            addCount++;
            return super.add(e);
        }
        @Override public boolean addAll(Collection<? extends E> c) {
            addCount += c.size();
            return super.addAll(c); // forwards directly to wrapped Set -> NO double count
        }
        int getAddCount() { return addCount; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. 1-to-Many Association ===");
        Department eng = new Department("Engineering");
        eng.addEmployee(new Employee("Ananya"));
        eng.addEmployee(new Employee("Vikram"));
        System.out.println(eng.title + " count=" + eng.getEmployees().size());

        System.out.println("=== 2. Bidirectional M:N Association ===");
        BiStudent s1 = new BiStudent("Kabir");
        BiCourse cs101 = new BiCourse("CS101");
        BiCourse cs202 = new BiCourse("CS202");
        s1.enroll(cs101);
        s1.enroll(cs202);
        s1.enroll(cs101); // duplicate ignored
        System.out.println(s1.name + " courses=" + s1.getCourses().size()
                + ", CS101 students=" + cs101.getStudents().size()
                + ", CS202 students=" + cs202.getStudents().size());

        System.out.println("=== 3. Effective Java Item 18 ForwardingSet Wrapper ===");
        InstrumentedForwardingSet<String> hs = new InstrumentedForwardingSet<>(new HashSet<>());
        hs.addAll(List.of("Snap", "Crackle", "Pop"));
        Set<String> asSet = hs; // valid Set<String> subtype!
        System.out.println("HashSet-backed addCount=" + hs.getAddCount() + ", size=" + asSet.size());

        InstrumentedForwardingSet<String> ts = new InstrumentedForwardingSet<>(new TreeSet<>());
        ts.addAll(List.of("Banana", "Apple", "Cherry"));
        System.out.println("TreeSet-backed addCount=" + ts.getAddCount() + ", sorted=" + ts);
    }
}
