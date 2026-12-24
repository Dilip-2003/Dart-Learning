public class GenericLimitsErr<T> {
    T badInstance() { return new T(); }
    T[] badArray(int n) { return new T[n]; }
}
