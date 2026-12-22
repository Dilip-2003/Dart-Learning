abstract class WeakAbs {
    protected abstract void runTask();
}
class WeakAbsErr {
    public static void main(String[] args) {
        WeakAbs w = new WeakAbs() { void runTask() {} };
    }
}
