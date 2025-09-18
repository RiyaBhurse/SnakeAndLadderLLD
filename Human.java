public class Human extends Player {
    public Human(String name, int x, int y) {
        this.name = name;
        this.position = new Pair(x, y);
    }

    @Override
    public Player clone() {
        return new Human(name, position.getX(), position.getY());
    }
}
