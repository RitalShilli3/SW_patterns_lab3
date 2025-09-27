package lab3;

import java.util.ArrayList;
import java.util.List;

// Concrete prototype
public class GameLevel implements LevelPrototype{

String name;
    List<Obstacle> obstacles = new ArrayList<>();
    List<Enemy> enemies = new ArrayList<>();

    GameLevel(String name) {
        this.name = name;
    }

    public void addObstacle(Obstacle o) {
        obstacles.add(o);
    }

    public void addEnemy(Enemy e) {
        enemies.add(e);
    }

    @Override
    public LevelPrototype clone() {
        GameLevel copy = new GameLevel(this.name);
        for (Obstacle o : this.obstacles) {
            copy.obstacles.add(new Obstacle(o.kind, o.x, o.y));
        }
        for (Enemy e : this.enemies) {
            copy.enemies.add(new Enemy(e.species, e.x, e.y, e.hitPoints));
        }
        return copy;
    }

    @Override
    public void describe() {
        System.out.println("Level: " + name);
        System.out.println(" Obstacles:");
        for (Obstacle o : obstacles) {
            System.out.println("  - " + o);
        }
        System.out.println(" Enemies:");
        for (Enemy e : enemies) {
            System.out.println("  - " + e);
        }
    }
}
