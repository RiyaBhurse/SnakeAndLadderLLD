public class Dice {
    private static Dice instance;
    private final int sides;

    private Dice(int sides) {
        this.sides = sides;
    }

    public static Dice getInstance(int sides) {
        if (instance == null) {
            synchronized (Dice.class) {
                if (instance == null) {
                    instance = new Dice(sides);
                }
            }
        }
        return instance;
    }

    public int roll() {
        return (int) (Math.random() * sides) + 1;
    }
}
