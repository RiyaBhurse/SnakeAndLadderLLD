public class Dice {
    private static Dice instance;
    private int sides;
    private Dice() {}
    public static Dice getInstance(int sides) {
        if(instance == null) {
            synchronized(Dice.class) {
                if(instance == null) {
                    instance = new Dice();
                    instance.sides = sides;
                }
            }
        }
        return instance;
    }
    public int roll() {
        return (int)(Math.random() * sides) + 1;
    }
}
