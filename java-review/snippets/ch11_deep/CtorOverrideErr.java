class CtorOverrideBase {
    CtorOverrideBase() {}
}
class CtorOverrideChild extends CtorOverrideBase {
    @Override
    CtorOverrideBase() {} // Illegal: cannot override constructor (and wrong name -> method missing return type)
}
