package lab3;

public class Main {
    public static void main(String[] args) {
    
        // Task no. 1: --------------------------------------------------
        System.out.println("\t---- task 1: ----");
        DocumentPrototype atricleTemplate = new Article("this is a demo", "two columns");
        DocumentPrototype clonedAtricle = (Article)atricleTemplate.clone();

        atricleTemplate.showInfo();
        clonedAtricle.showInfo();


        // Task no. 2: --------------------------------------------------
        System.out.println("\t---- task 2: ----");
        // Create prototype level
            GameLevel baseLevel = new GameLevel("Prototype - Forest Outpost");
            baseLevel.addObstacle(new Obstacle("Rock", 10, 5));
            baseLevel.addObstacle(new Obstacle("Tree", 3, 7));
            baseLevel.addEnemy(new Enemy("Goblin", 5, 6, 30));
            baseLevel.addEnemy(new Enemy("Archer", 12, 4, 20));

            // Clone and customize (Hard variant)
            GameLevel hardVariant = (GameLevel) baseLevel.clone();
            hardVariant.name = "Forest Outpost - Hard";
            hardVariant.enemies.get(0).x = 8;
            hardVariant.enemies.get(0).hitPoints = 40;
            hardVariant.addEnemy(new Enemy("creeper", 9, 9, 45));


            System.out.println("==== Base Prototype ====");
            baseLevel.describe();

            System.out.println("==== Hard Variant =====");
            hardVariant.describe();

        
    }
}