import java.util.List;
import java.util.ArrayList;
public abstract class Board {
    private static Board instance;
    int m;
    int matrix[][];
    List<Entity> entities;
    private Board() {}
    public static Board getInstance(int m, List<Entity> entities) {
        if(instance == null) {
            synchronized(Board.class) {
                if(instance == null) {
                    instance = new Board() {};
                    instance.m = m;
                    instance.matrix = new int[m][m];
                    // deep copy
                    instance.entities = new ArrayList<>();
                    for(Entity entity : entities) {
                        instance.entities.add(entity.clone());
                    }
                }
            }
        }
        return instance;
    }
}
