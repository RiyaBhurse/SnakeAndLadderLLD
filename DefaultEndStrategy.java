public class DefaultEndStrategy implements EndStrategy {
    @Override
    public boolean checkWinCondition(Player player, int lastCell) {
        return player.getPosition() == lastCell;
    }
}