public class Snake extends Entity {
    @Override
    void move() {
        System.out.println("Snake Moved");
    }
    @Override
    public Entity clone() {
        Snake snake = new Snake();
        snake.start = this.start;
        snake.end = this.end;
        return snake;
    }

}
