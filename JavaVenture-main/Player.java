/**
 * Player - Player Character Class
 * Represents the player with health, score, and combat stats.
 * 
 * OOP PRINCIPLES: INHERITANCE & ENCAPSULATION
 * - INHERITANCE: Player extends GameObject (inherits name, position, abstract methods)
 * - ENCAPSULATION: All fields are private (username, health, score)
 * - Data is protected and accessed only through getter/setter methods
 * - Methods like takeDamage() and heal() control how health changes
 */
public class Player extends GameObject {
    
    // ========================================================
    // INSTANCE VARIABLES
    // ========================================================
    private String username;    // Player display name
    private int health;         // Current health points
    private int score;          // Accumulated score
    
    // ========================================================
    // CONSTANTS
    // ========================================================
    private static final int MAX_HEALTH = 100;          // Health cap
    private static final String LABEL_HEALTH = "[HP]";  // Display label
    private static final String LABEL_SCORE = "[SCORE]"; // Display label
    
    // ========================================================
    // CONSTRUCTOR
    // ========================================================
    public Player(String username, int health) {
        super("Player", 0, 0);
        this.username = username;
        this.health = health;
        this.score = 0;
    }
    
    // ========================================================
    // GETTERS - Access player state
    // ========================================================
    /**
     * @return player's display name.
     */
    public String getUsername() {
        return username;
    }
    
    /**
     * @return current health (0 to max).
     */
    public int getHealth() {
        return health;
    }

    /**
     * @return maximum health cap.
     */
    public int getMaxHealth() {
        return MAX_HEALTH;
    }
    
    // ========================================================
    // HEALTH MANAGEMENT
    // ========================================================
    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > MAX_HEALTH) {
            this.health = MAX_HEALTH;
        } else {
            this.health = health;
        }
    }
    
    // ========================================================
    // SCORE MANAGEMENT
    // ========================================================
    /**
     * @return accumulated score.
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Safely add positive points to the player's score.
     */
    public void addScore(int points) {
        if (points > 0) {
            this.score += points;
        }
    }
    
    /**
     * Reduces health by the specified positive damage value.
     */
    public void takeDamage(int damage) {
        if (damage > 0) {
            this.health -= damage;
            if (this.health < 0) {
                this.health = 0;
            }
        }
    }
    
    /**
     * Restores health up to the maximum cap.
     */
    public void heal(int amount) {
        if (amount > 0) {
            this.health += amount;
            if (this.health > MAX_HEALTH) {
                this.health = MAX_HEALTH;
            }
        }
    }
    
    /**
     * @return true if health is above zero.
     */
    public boolean isAlive() {
        return health > 0;
    }
    
    // ========================================================
    // GAMEOBJECT OVERRIDES
    // ========================================================
    @Override
    public String getDescription() {
        return String.format("Player: %s | %s %d | %s %d",
            username, LABEL_HEALTH, health, LABEL_SCORE, score);
    }
    
    @Override
    public void interact() {
        System.out.println(username + " is ready for adventure!");
    }
    
    @Override
    public String toString() {
        int barLength = 10;
        int filled = (int) Math.round((double) health / MAX_HEALTH * barLength);
        filled = Math.max(0, Math.min(barLength, filled));
        StringBuilder healthBar = new StringBuilder();
        for (int i = 0; i < barLength; i++) {
            healthBar.append(i < filled ? '█' : '░');
        }
        return String.format("%s [%s] %d/%d | %s %d",
            LABEL_HEALTH, healthBar.toString(), health, MAX_HEALTH, LABEL_SCORE, score);
    }
}
