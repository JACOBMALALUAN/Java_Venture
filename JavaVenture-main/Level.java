/**
 * Level - Game Level Generator
 * Creates themed levels with different enemy configurations.
 * 
 * OOP PRINCIPLES: ENCAPSULATION & POLYMORPHISM
 * - ENCAPSULATION: Private fields (levelNumber, name, enemies list)
 * - POLYMORPHISM: Stores Enemy objects but creates MinorEnemy/MajorEnemy/BossEnemy
 * - getEnemies() returns list that can hold any Enemy subclass
 * - Level generation logic is hidden inside private generateLevel()
 */
public class Level {
    private int levelNumber;
    private String name;
    private java.util.List<Enemy> enemies;
    
    public Level(int levelNumber) {
        this.levelNumber = levelNumber;
        this.enemies = new java.util.ArrayList<>();
        generateLevel();
    }
    
    /**
     * Generates enemies and sets the level name based on the level number.
     * Enemy names are kept under 18 chars to fit within ASCII display boxes.
     */
    private void generateLevel() {
        switch (levelNumber) {
            case 1:
                name = "The Beginning";
                enemies.add(new MinorEnemy("Null Nibbler", 5, 5));
                enemies.add(new MinorEnemy("Syntax Sprite", 10, 8));
                break;
            case 2:
                name = "Rising Challenge";
                enemies.add(new MinorEnemy("Loop Gremlin", 3, 4));
                enemies.add(new MajorEnemy("Brace Phantom", 12, 7));
                break;
            case 3:
                name = "Mid-Point Trial";
                enemies.add(new MajorEnemy("Type Wraith", 8, 5));
                enemies.add(new MajorEnemy("Stack Specter", 15, 10));
                break;
            case 4:
                name = "Advanced Territory";
                enemies.add(new MajorEnemy("Runtime Beast", 6, 8));
                enemies.add(new BossEnemy("Concurrency Hydra", 18, 12));
                break;
            case 5:
                name = "Final Showdown";
                enemies.add(new BossEnemy("Data Dragon", 10, 10));
                enemies.add(new BossEnemy("Logic Colossus", 20, 15));
                break;
            default:
                name = "Unknown Level";
                enemies.add(new MinorEnemy("Wandering Bug", 5, 5));
        }
    }
    
    public int getLevelNumber() {
        return levelNumber;
    }
    
    public String getName() {
        return name;
    }
    
    public java.util.List<Enemy> getEnemies() {
        return enemies;
    }
    
    @Override
    public String toString() {
        return "Level " + levelNumber + ": " + name + " (" + enemies.size() + " enemies)";
    }
}
