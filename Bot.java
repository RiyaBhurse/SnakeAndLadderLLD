public class Bot extends Player {
    public Bot(String name, int x, int y) {
        this.name = name;
        this.position = new Pair(x, y);
    }
    @Override
    public Player clone() {
        return new Bot(name, position.getX(), position.getY());
    }
}
