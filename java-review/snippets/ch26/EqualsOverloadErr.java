public class EqualsOverloadErr {
    final int id;
    EqualsOverloadErr(int id) { this.id = id; }

    @Override
    public boolean equals(EqualsOverloadErr other) {
        return other != null && this.id == other.id;
    }
}
