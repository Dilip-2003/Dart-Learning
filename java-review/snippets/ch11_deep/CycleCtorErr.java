class CycleCtorErr {
    CycleCtorErr() { this(1); }
    CycleCtorErr(int x) { this(); }
}
