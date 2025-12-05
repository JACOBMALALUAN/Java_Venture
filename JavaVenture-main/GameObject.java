/**
 * GameObject - Abstract Base Class
 * Parent class for all game entities (Player, Enemy).
 * 
 * OOP PRINCIPLE: ABSTRACTION
 * - This is an abstract class that defines a template for game objects
 * - Contains abstract methods interact() and getDescription()
 * - Hides implementation details, only exposes essential features
 * - Subclasses must provide their own implementations
 */
public abstract class GameObject {
    private String name;
    private int x;
    private int y;
    
    public GameObject(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getX() {
        return x;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setY(int y) {
        this.y = y;
    }
 
    public abstract void interact();

    public abstract String getDescription();
}
