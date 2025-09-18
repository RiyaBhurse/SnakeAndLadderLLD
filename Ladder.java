public class Ladder extends Entity {
    @Override
    void move() {
        System.out.println("Ladder Moved");
    }
    @Override
    public Entity clone() {
        Ladder ladder = new Ladder();
        ladder.start = this.start;
        ladder.end = this.end;
        return ladder;
    }

}
