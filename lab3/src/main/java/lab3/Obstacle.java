package lab3;

public class Obstacle {

    String kind;
    int x, y;

    public Obstacle(String kind, int x, int y) { 

        this.kind = kind; 
        this.x = x; 
        this.y = y; 
    }
    
    public String toString() { 
        return kind + " @ " + x + "," + y; 
    }
}
