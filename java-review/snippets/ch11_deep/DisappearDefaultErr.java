class NoDefault {
    NoDefault(int x) {}
}
class DisappearDefaultErr {
    public static void main(String[] args) {
        new NoDefault();
    }
}
