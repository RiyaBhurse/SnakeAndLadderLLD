public abstract class Entity implements Cloneable {
    int start;
    int end; 
    abstract void move();
    public abstract Entity clone();
}
