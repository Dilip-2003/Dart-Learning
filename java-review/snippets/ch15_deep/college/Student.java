package college;

public class Student {
    public String pubName = "College Public";
    protected String protNote = "College Protected";
    String pkgNote = "College Package-Private";
    private String privSecret = "College Private";

    public void print() {
        System.out.println("College Student (" + privSecret + ")");
    }
}
