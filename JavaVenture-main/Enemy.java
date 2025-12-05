/**
 * Enemy - Enemy Character Classes
 * Base enemy class and subclasses (MinorEnemy, MajorEnemy, BossEnemy)
 * 
 * OOP PRINCIPLES: INHERITANCE & POLYMORPHISM
 * - INHERITANCE: Enemy extends GameObject; MinorEnemy/MajorEnemy/BossEnemy extend Enemy
 * - POLYMORPHISM: Each enemy type overrides interact() and displayArt() differently
 * - Same method name, different behavior based on object type
 * - Enables treating all enemies uniformly while having unique behaviors
 */
public class Enemy extends GameObject {
    
    // ========================================================
    // INSTANCE VARIABLES
    // ========================================================
    private int questionCount;       // Questions to defeat this enemy
    private String encounterMessage; // Message shown on encounter
    
    // ========================================================
    // CONSTRUCTOR
    // ========================================================
    public Enemy(String name, int x, int y, int questionCount, String encounterMessage) {
        super(name, x, y);
        this.questionCount = questionCount;
        this.encounterMessage = encounterMessage;
    }
    
    // ========================================================
    // GETTERS
    // ========================================================
    public int getQuestionCount() {
        return questionCount;
    }
    
    public String getEncounterMessage() {
        return encounterMessage;
    }
    
    @Override
    public String getDescription() {
        return getName() + " blocks your path!";
    }
    
    @Override
    public void interact() {
        System.out.println(encounterMessage);
    }
    
    public void displayArt() {
        System.out.println("[ ENEMY ]");
    }
}

/**
 * ============================================================
 * MinorEnemy - Easy Difficulty (1 Question)
 * ============================================================
 */
class MinorEnemy extends Enemy {
    public MinorEnemy(int x, int y) {
        this("Code Bug", x, y);
    }

    public MinorEnemy(String enemyName, int x, int y) {
        super(enemyName, x, y, 1, "Minor threat detected: " + enemyName + "! Answer 1 question to squash it!");
    }
    
    @Override
    public void displayArt() {
        String title = getName().toUpperCase();
        if (title.length() > 12) title = title.substring(0, 12);
        String displayName = title + " (EASY)";
        
        System.out.println();
        System.out.println("        ╔══════════════════════╗");
        System.out.printf("        ║ %-20s ║%n", displayName);
        System.out.println("        ╚══════════════════════╝");
        System.out.println();
        System.out.println("              /\\___/\\");
        System.out.println("             ( o   o )");
        System.out.println("             (  =^=  )");
        System.out.println("              )     (");
        System.out.println("             /       \\");
        System.out.println("            (  )   (  )");
        System.out.println("           (   ) _ (   )");
        System.out.println("          (____) (____) ");
        System.out.println();
        System.out.println("        ╔══════════════════════╗");
        System.out.println("        ║ Difficulty: * EASY   ║");
        System.out.println("        ║ Questions:  1        ║");
        System.out.println("        ║ Threat:     Low      ║");
        System.out.println("        ╚══════════════════════╝");
        System.out.println();
    }
    
    @Override
    public void interact() {
        displayArt();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║  [BUG] %-51s║%n", getEncounterMessage());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}

/**
 * ============================================================
 * MajorEnemy - Medium Difficulty (2 Questions)
 * ============================================================
 */
class MajorEnemy extends Enemy {
    public MajorEnemy(int x, int y) {
        this("Syntax Error", x, y);
    }

    public MajorEnemy(String enemyName, int x, int y) {
        super(enemyName, x, y, 2, "Critical issue ahead: " + enemyName + "! Answer 2 questions to debug!");
    }
    
    @Override
    public void displayArt() {
        String title = getName().toUpperCase();
        if (title.length() > 17) title = title.substring(0, 17);
        String displayName = title + " (MEDIUM)";
        
        System.out.println();
        System.out.println("        ╔════════════════════════════╗");
        System.out.printf("        ║ %-26s ║%n", displayName);
        System.out.println("        ╚════════════════════════════╝");
        System.out.println();
        System.out.println("              _______________");
        System.out.println("             /               \\");
        System.out.println("            |  X         X   |");
        System.out.println("            |                |");
        System.out.println("            |     -----      |");
        System.out.println("            |    ///////     |");
        System.out.println("            |     \\___/      |");
        System.out.println("             \\_______________/");
        System.out.println("                 |     |");
        System.out.println("              ---|     |---");
        System.out.println("             /   |     |   \\");
        System.out.println("            /    |     |    \\");
        System.out.println("                 |     |");
        System.out.println("                /       \\");
        System.out.println("               /         \\");
        System.out.println();
        System.out.println("        ╔════════════════════════════╗");
        System.out.println("        ║ Difficulty: ** MEDIUM      ║");
        System.out.println("        ║ Questions:  2              ║");
        System.out.println("        ║ Threat:     Moderate       ║");
        System.out.println("        ╚════════════════════════════╝");
        System.out.println();
    }
    
    @Override
    public void interact() {
        displayArt();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║  [WARNING] %-47s║%n", getEncounterMessage());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    @Override
    public String getDescription() {
        return "A challenging " + getName() + " appears!";
    }
}

/**
 * ============================================================
 * BossEnemy - Hard Difficulty (3 Questions)
 * ============================================================
 */
class BossEnemy extends Enemy {
    public BossEnemy(int x, int y) {
        this("Logic Exception", x, y);
    }

    public BossEnemy(String enemyName, int x, int y) {
        super(enemyName, x, y, 3, "Boss encounter: " + enemyName + "! Answer 3 questions to overcome!");
    }
    
    @Override
    public void displayArt() {
        String title = getName().toUpperCase();
        if (title.length() > 22) title = title.substring(0, 22);
        
        System.out.println();
        System.out.println("    ╔══════════════════════════════════════╗");
        System.out.printf("    ║  *** BOSS: %-24s ║%n", title);
        System.out.println("    ╚══════════════════════════════════════╝");
        System.out.println();
        System.out.println("              ###################");
        System.out.println("            ##                   ##");
        System.out.println("           ##   @@@       @@@    ##");
        System.out.println("          ##    @@@       @@@     ##");
        System.out.println("          ##                       ##");
        System.out.println("          ##        ###            ##");
        System.out.println("          ##    /////////////     ##");
        System.out.println("           ##   ===========      ##");
        System.out.println("            ##                   ##");
        System.out.println("              ###################");
        System.out.println("                  ||    ||");
        System.out.println("                ==||====||==");
        System.out.println("                 /||    ||\\");
        System.out.println("                / ||    || \\");
        System.out.println("               /  ||    ||  \\");
        System.out.println("                  ||    ||");
        System.out.println("                 /  \\  /  \\");
        System.out.println("                /    \\/    \\");
        System.out.println();
        System.out.println("    ╔══════════════════════════════════════╗");
        System.out.println("    ║ Difficulty: *** HARD (BOSS)         ║");
        System.out.println("    ║ Questions:  3                       ║");
        System.out.println("    ║ Threat:     EXTREME                 ║");
        System.out.println("    ║ Warning:    Maximum Challenge!      ║");
        System.out.println("    ╚══════════════════════════════════════╝");
        System.out.println();
    }
    
    @Override
    public void interact() {
        displayArt();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║  [BOSS BATTLE] %-43s║%n", getEncounterMessage());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    @Override
    public String getDescription() {
        return ">>> BOSS: " + getName() + " - This will be tough! <<<";
    }
}
