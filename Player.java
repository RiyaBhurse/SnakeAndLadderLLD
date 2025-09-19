public abstract class Player {
    protected String name;
    protected int position; 

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        this.position = pos;
    }

    public void moveForward(int steps, int lastCell, boolean requireExact) {
        int target = position + steps;
        if (target > lastCell && requireExact)
            return; // stay put if exact roll required
        if (target > lastCell)
            target = lastCell;
        position = target;
    }
}
