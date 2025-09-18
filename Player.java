
public abstract class Player {
    String name;
    Pair position;
    public abstract Player clone();
    public void setName(String name) {
        this.name = name;
    }
}
