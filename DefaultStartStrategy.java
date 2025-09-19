public class DefaultStartStrategy implements StartStrategy {
    @Override
    public void apply(java.util.Collection<Player> players) {
        for (Player p : players) {
            p.setPosition(0);
        }
    }
}