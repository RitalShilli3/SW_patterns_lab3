package lab3;

public class Enemy {

    String species;
    int x, y;
    int hitPoints;

    public Enemy(String species, int x, int y, int hitPoints) { 
        this.species = species;
        this.x = x;
        this.y = y;
        this.hitPoints = hitPoints;
    }

    public String toString() {
        return species + " @ " + x + "," + y + " (hp = " + hitPoints + ")"; 
    }
}
