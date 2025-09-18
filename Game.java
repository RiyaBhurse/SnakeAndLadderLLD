import java.util.Deque;

public class Game implements GameStrategy, StartStrategy, EndStrategy {
    public static void main(String[] args) {
        System.out.println("Game Started");

        Deque<Player> players = new java.util.ArrayDeque<>();
        players.add(new Human("Riya", 0, 0));
        players.add(new Bot("Bot1", 0, 0));
        players.add(new Bot("Bot2", 0, 0));
        players.add(new Human("Rushikesh", 0, 0));

        java.util.List<Entity> entities = new java.util.ArrayList<>();
        Snake snake1 = new Snake();
        snake1.start = 14;
        snake1.end = 7;
        entities.add(snake1);
        Snake snake2 = new Snake();
        snake2.start = 98;
        snake2.end = 79;
        entities.add(snake2);
        Ladder ladder1 = new Ladder();
        ladder1.start = 3;
        ladder1.end = 22;
        entities.add(ladder1);
        Ladder ladder2 = new Ladder();
        ladder2.start = 5;
        ladder2.end = 8;
        entities.add(ladder2);

        Board board = Board.getInstance(10, entities);
        

        System.out.println(board);
    }

}
