public class IslandOfIsolation {
    static class Node {
        Node partner;
    }

    public static void main(String[] args) {
        Node n1 = new Node();
        Node n2 = new Node();
        n1.partner = n2;
        n2.partner = n1;
        n1 = null;
        n2 = null;
        System.out.println("Both nodes now unreachable from GC Roots");
    }
}
