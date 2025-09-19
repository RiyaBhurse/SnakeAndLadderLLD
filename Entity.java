public abstract class Entity {
    protected int start;
    protected int end;

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }
    // returns the final position after applying the entity
    public abstract int apply(int from);
}
