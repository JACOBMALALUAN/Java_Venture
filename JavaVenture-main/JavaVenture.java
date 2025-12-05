/**
 * ============================================================
 * JavaVenture - Main Game Controller
 * ============================================================
 * An educational Java console game combining quiz and combat.
 * Players answer Java programming questions to defeat enemies.
 * ============================================================
 * 
 * THE 4 OOP PRINCIPLES DEMONSTRATED IN THIS PROJECT:
 * 
 * 1. ENCAPSULATION - Data hiding with private fields + public methods
 *    -> Player.java, Question.java, Leaderboard.java, QuestionBank.java
 *    -> Private fields accessed only through getters/setters
 * 
 * 2. INHERITANCE - Child classes inherit from parent classes
 *    -> Enemy extends GameObject
 *    -> Player extends GameObject
 *    -> MinorEnemy/MajorEnemy/BossEnemy extend Enemy
 * 
 * 3. POLYMORPHISM - Same method, different behavior based on object type
 *    -> interact() method implemented differently in Player vs Enemy
 *    -> displayArt() shows different ASCII art per enemy type
 * 
 * 4. ABSTRACTION - Hide complexity, show only essential features
 *    -> GameObject is abstract class with abstract methods
 *    -> QuestionBank hides shuffling logic, exposes getNextQuestion()
 * 
 * EXCEPTION HANDLING:
 *    -> try-catch blocks for input validation (NumberFormatException)
 *    -> File I/O exceptions handled in Leaderboard.java (IOException)
 *    -> Graceful error recovery prevents crashes
 * ============================================================
 */

public class JavaVenture {
    
    // ========================================================
    // INSTANCE VARIABLES - Game State
    // ========================================================
    private java.util.Scanner scanner;          
    private Player player;                       
    private Level currentLevel;                
    private Leaderboard leaderboard;            
    private QuestionBank questionBank;          
    private int currentLevelNumber;             
    private boolean isGameRunning;              
    private java.util.List<String> gameLog;     
    private String gameStartTime;               
    private int comboCount;                     
    private int totalQuestionsAsked;            
    private int totalCorrectAnswers;            
    private int hintsUsed;                      
    private long levelStartTime;                
    private java.util.List<Long> levelTimes;    
    private int levelBonusPoints;               
    // ========================================================
    // GAME CONSTANTS - Balance Settings
    // ========================================================
    private static final int MAX_LEVELS = 5;           
    private static final int STARTING_HEALTH = 100;    
    private static final int POINTS_PER_CORRECT = 10;  
    private static final int DAMAGE_PER_WRONG = 25;    
    private static final int COMBO_BONUS = 5;          
    private static final int MAX_HINTS = 3;            
    
    // ========================================================
    // CONSTRUCTOR - Initialize Game
    // ========================================================
    public JavaVenture() {
        this.scanner = new java.util.Scanner(System.in);
        this.leaderboard = new Leaderboard();
        this.questionBank = new QuestionBank();
        this.currentLevelNumber = 1;
        this.isGameRunning = true;
        this.gameLog = new java.util.ArrayList<>();
        this.comboCount = 0;
        this.totalQuestionsAsked = 0;
        this.totalCorrectAnswers = 0;
        this.hintsUsed = 0;
        this.levelTimes = new java.util.ArrayList<>();
        this.levelBonusPoints = 0;
    }
    
    // ========================================================
    // GAME ENTRY POINT
    // ========================================================
    /**
     * Starts the game and keeps the main menu running until the player exits.
     */
    public void start() {
        displayWelcomeScreen();
        
        while (isGameRunning) {
            showMainMenu();
        }
        
        scanner.close();
    }
    
    private void displayWelcomeScreen() {
        clearScreen();
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           J  A  V  A     V  E  N  T  U  R  E             ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║                                                          ║");
        System.out.println("║        An Epic Educational Java Adventure Game!          ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    // ========================================================
    // MENU SYSTEM
    // ========================================================
    /**
     * Displays the main menu and routes the player's selection.
     */
    private void showMainMenu() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      MAIN MENU                           ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  [1] Start New Game     - Begin your adventure           ║");
        System.out.println("║  [2] View Leaderboard   - See top players                ║");
        System.out.println("║  [3] Game Instructions  - Learn how to play              ║");
        System.out.println("║  [4] Statistics         - View game stats                ║");
        System.out.println("║  [5] Reset Leaderboard  - Clear saved scores             ║");
        System.out.println("║  [6] Exit               - Quit game                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        Integer choice = readIntWithExit("Choose an option (1-6 or 'exit'): ", 1, 6, true);
        if (choice == null) {
            exitGame();
            return;
        }
        
        switch (choice) {
            case 1:
                startNewGame();
                break;
            case 2:
                leaderboard.display();
                break;
            case 3:
                displayInstructions();
                break;
            case 4:
                displayStatistics();
                break;
            case 5:
                resetLeaderboard();
                break;
            case 6:
                exitGame();
                break;
            default:
                System.out.println("Invalid option. Please choose 1-6.");
        }
    }
    
    /**
     * Prints the gameplay instructions and scoring breakdown.
     */
    private void displayInstructions() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              HOW TO PLAY JAVAVENTURE                    ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║                                                          ║");
        System.out.println("║  OBJECTIVE:                                              ║");
        System.out.println("║  -> Navigate through 5 challenging levels                ║");
        System.out.println("║  -> Answer Java programming questions correctly          ║");
        System.out.println("║  -> Defeat all enemies to win!                           ║");
        System.out.println("║                                                          ║");
        System.out.println("║  SCORING & HEALTH:                                       ║");
        System.out.println("║  [CORRECT] Correct answer:  +10 points (no damage)       ║");
        System.out.println("║  [WRONG] Wrong answer:    -25 health, 0 points           ║");
        System.out.println("║  [COMBO] Combo bonus:     +" + COMBO_BONUS + " points per combo level       ║");
        System.out.println("║  [HP] " + STARTING_HEALTH + " HP                                             ║");
        System.out.println("║                                                          ║");
        System.out.println("║  SPECIAL FEATURES:                                       ║");
        System.out.println("║  - Combo System: Chain correct answers for bonus!        ║");
        System.out.println("║  - Hints: Use up to " + MAX_HINTS + " hints per game (type 'hint')       ║");
        System.out.println("║  - Level Timer: Track your speed through each level      ║");
        System.out.println("║  - Game Logs: All sessions are saved automatically       ║");
        System.out.println("║                                                          ║");
        System.out.println("║  ENEMY TYPES:                                            ║");
        System.out.println("║  [*]   Code Bug       - Easy    (1 question)             ║");
        System.out.println("║  [**]  Syntax Error   - Medium  (2 questions)            ║");
        System.out.println("║  [***] Logic Exception - Hard   (3 questions)            ║");
        System.out.println("║                                                          ║");
        System.out.println("║  TIPS:                                                   ║");
        System.out.println("║  -> Read questions carefully before answering            ║");
        System.out.println("║  -> Build combos to maximize your score                  ║");
        System.out.println("║  -> Save hints for difficult boss battles                ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    // ========================================================
    // NEW GAME SETUP
    // ========================================================
    /**
     * Collects player info and prepares a fresh game session.
     */
    private void startNewGame() {
        System.out.println();
        System.out.print("Enter your username (or type 'exit' to cancel): ");
        String username = scanner.nextLine().trim();
        if (username.equalsIgnoreCase("exit") || username.equalsIgnoreCase("quit")) {
            System.out.println("Returning to main menu.");
            return;
        }
        if (username.isEmpty()) {
            System.out.println("Username cannot be empty!");
            return;
        }
        
        player = new Player(username, STARTING_HEALTH);
        currentLevelNumber = 1;
        gameLog = new java.util.ArrayList<>();
        gameStartTime = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        comboCount = 0;
        totalQuestionsAsked = 0;
        totalCorrectAnswers = 0;
        hintsUsed = 0;
        levelTimes = new java.util.ArrayList<>();
        levelBonusPoints = 0;
        questionBank.resetDeck();
        
        gameLog.add("╔══════════════════════════════════════════════════════════╗");
        gameLog.add("║           J  A  V  A     V  E  N  T  U  R  E             ║");
        gameLog.add("╠══════════════════════════════════════════════════════════╣");
        gameLog.add("║        An Epic Educational Java Adventure Game!          ║");
        gameLog.add("╚══════════════════════════════════════════════════════════╝");
        gameLog.add("");
        gameLog.add("Player: " + username);
        gameLog.add("Game Started: " + gameStartTime);
        gameLog.add("Starting Health: " + STARTING_HEALTH);
       
        System.out.println();
        System.out.println("Welcome, " + username + "! Your adventure begins...");
        System.out.println("Press Enter to start, or type 'exit' to cancel...");
        String startInput = scanner.nextLine().trim();
        if (startInput.equalsIgnoreCase("exit") || startInput.equalsIgnoreCase("quit")) {
            System.out.println("Game start canceled.");
            return;
        }
        
        playGame();
    }
    
    // ========================================================
    // MAIN GAME LOOP
    // ========================================================
    /**
     * Runs the level loop until the player finishes or loses.
     */
    private void playGame() {
        while (currentLevelNumber <= MAX_LEVELS && player.isAlive()) {
            currentLevel = new Level(currentLevelNumber);
            levelBonusPoints = 0;
            displayLevelHeader();
            int scoreBeforeLevel = player.getScore();
            int correctBeforeLevel = totalCorrectAnswers;
            int healthBeforeLevel = player.getHealth();
            playCurrentLevel();
            
            if (player.isAlive()) {
                displayLevelComplete(scoreBeforeLevel, correctBeforeLevel, healthBeforeLevel);
                currentLevelNumber++;
                if (currentLevelNumber <= MAX_LEVELS) {
                    System.out.println();
                    System.out.println("Press Enter to continue to the next challenge...");
                    scanner.nextLine();
                }
            }
        }
        
        endGame();
    }
    
    // ========================================================
    // LEVEL DISPLAY METHODS
    // ========================================================
    /**
     * Shows the current level banner and timestamps the start.
     */
    private void displayLevelHeader() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println(String.format("║                     LEVEL %d                              ║", currentLevelNumber));
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println(String.format("║  %-54s  ║", currentLevel.getName()));
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        levelStartTime = System.currentTimeMillis();
    }
    
    /**
     * Summarizes level results, tracking time and score deltas.
     */
    private void displayLevelComplete(int scoreBeforeLevel, int correctBeforeLevel, int healthBeforeLevel) {
        long levelTime = (System.currentTimeMillis() - levelStartTime) / 1000;
        levelTimes.add(levelTime);
        int levelScoreGain = player.getScore() - scoreBeforeLevel;
        int correctThisLevel = Math.max(0, totalCorrectAnswers - correctBeforeLevel);
        int basePointsEarned = correctThisLevel * POINTS_PER_CORRECT;
        int bonusPointsEarned = Math.max(0, levelBonusPoints);
        int healthLost = Math.max(0, healthBeforeLevel - player.getHealth());
        int healthAfter = player.getHealth();
        int recovery = 0;
        if (player.isAlive()) {
            recovery = Math.min(10, player.getMaxHealth() - healthAfter);
            if (recovery > 0) {
                player.heal(recovery);
                healthAfter = player.getHealth();
            }
        }
        
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println(String.format("║               LEVEL %d COMPLETE!                          ║", currentLevelNumber));
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  Great job! You're getting stronger!                     ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println(String.format("║  Time         : %-40s ║", levelTime + " seconds"));
        System.out.println(String.format("║  Health       : %-40s ║", healthAfter + "/" + STARTING_HEALTH + (healthLost > 0 ? " (-" + healthLost + " lost)" : "")));
        if (recovery > 0) {
            System.out.println(String.format("║  Recovery     : %-40s ║", "+" + recovery + " HP for clearing level"));
        }
        System.out.println(String.format("║  Score        : %-40s ║", player.getScore() + " (+" + levelScoreGain + " this level)"));
        System.out.println(String.format("║  Base Points  : %-40s ║", basePointsEarned));
        System.out.println(String.format("║  Combo Bonus  : %-40s ║", bonusPointsEarned));
        if (comboCount > 1) {
            System.out.println(String.format("║  Combo Streak : %-40s ║", comboCount + "x active"));
        }
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        gameLog.add("LEVEL " + currentLevelNumber + " COMPLETED!");
        gameLog.add("  Time: " + levelTime + " seconds");
        gameLog.add("  Health Remaining: " + healthAfter);
        if (healthLost > 0) {
            gameLog.add("  Health Lost: " + healthLost);
        }
        if (recovery > 0) {
            gameLog.add("  Recovery: +" + recovery + " HP for level clear");
        }
        gameLog.add("  Current Score: " + player.getScore());
        gameLog.add("  Base Points: " + basePointsEarned);
        gameLog.add("  Combo Bonus: " + bonusPointsEarned);
        gameLog.add("");
        levelBonusPoints = 0;
    }
    
    // ========================================================
    // COMBAT SYSTEM
    // ========================================================
    /**
     * Iterates through enemies present in the current level.
     */
    private void playCurrentLevel() {
        java.util.List<Enemy> enemies = currentLevel.getEnemies();
        
        gameLog.add(String.format(">>> LEVEL %d <<<", currentLevelNumber) + ": " + currentLevel.getName());
        gameLog.add("  Enemies: " + enemies.size());
        gameLog.add("");
        
        System.out.println();
        System.out.println(enemies.size() + " enemies stand in your way!");
        displayProgressBar(0, enemies.size());
        
        for (int i = 0; i < enemies.size(); i++) {
            if (!player.isAlive()) {
                break;
            }
            
            Enemy currentEnemy = enemies.get(i);
            System.out.println();
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.printf("║            ENEMY %d OF %d                        ║%n", (i + 1), enemies.size());
            System.out.println("╚════════════════════════════════════════════════╝");
            encounterEnemy(currentEnemy);
            
            if (player.isAlive()) {
                displayProgressBar(i + 1, enemies.size());
            }
        }
        
        if (player.isAlive()) {
            System.out.println();
            System.out.println("  [CORRECT] You found the exit! Level cleared!");
        }
    }
    
    /**
     * Handles the full encounter lifecycle for a specific enemy.
     */
    private void encounterEnemy(Enemy enemy) {
        enemy.interact();
        
        int questionsToAnswer = enemy.getQuestionCount();
        
        for (int i = 0; i < questionsToAnswer && player.isAlive(); i++) {
            Question question = questionBank.getNextQuestion();
            askQuestion(question, i + 1, questionsToAnswer);
        }
        
        if (player.isAlive()) {
            System.out.println();
            System.out.println("-- ENEMY DEFEATED --");
            gameLog.add("  -- ENEMY DEFEATED --");
            gameLog.add("");
        } else {
            gameLog.add("  Player defeated!");
            gameLog.add("");
        }
    }
    
    // ========================================================
    // QUESTION & ANSWER SYSTEM
    // ========================================================
    /**
     * Presents a question, processes hints, and updates scores/health.
     */
    private void askQuestion(Question question, int questionIndex, int questionsInEncounter) {
        totalQuestionsAsked++;
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║  [QUESTION] Question %d of %d                              ║%n", questionIndex, questionsInEncounter);
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║  %-54s  ║%n", question.getQuestionText());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        String[] choices = question.getChoices();
        for (int i = 0; i < choices.length; i++) {
            System.out.println((i + 1) + ". " + choices[i]);
        }
        
        System.out.println();
        boolean answered = false;
        while (!answered && player.isAlive()) {
            int hintsLeft = MAX_HINTS - hintsUsed;
            if (comboCount > 1) {
                System.out.println("Combo active: [COMBO] " + comboCount + "x | Bonus: +" + (comboCount * COMBO_BONUS) + " pts");
            }
            String hintPrompt = hintsLeft > 0 ? " or type 'hint' (" + hintsLeft + " left)" : "";
            System.out.print("-> Enter your answer (1-" + choices.length + hintPrompt + " or 'exit'): ");
            
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                System.out.println("You chose to exit the encounter. Ending current game.");
                gameLog.add("  [EXIT] Player exited during question.");
                player.setHealth(0);
                return;
            }
            if (input.equalsIgnoreCase("hint")) {
                if (hintsUsed < MAX_HINTS) {
                    giveHint(question);
                    hintsUsed++;
                    gameLog.add("  [HINT] Hint used - Remaining: " + (MAX_HINTS - hintsUsed));
                    continue;
                } else {
                    System.out.println("No hints remaining!");
                    continue;
                }
            }
            
            Integer answer = parseAnswer(input, 1, choices.length);
            if (answer == null) {
                System.out.println("Invalid input. Please enter a number between 1 and " + choices.length + ".");
                continue;
            }

            if (question.checkAnswer(answer - 1)) {
                comboCount++;
                int comboBonus = comboCount > 1 ? (comboCount - 1) * COMBO_BONUS : 0;
                int pointsEarned = POINTS_PER_CORRECT + comboBonus;
                player.addScore(pointsEarned);
                totalCorrectAnswers++;
                levelBonusPoints += comboBonus;
                System.out.println("✅ Correct! +" + POINTS_PER_CORRECT + " points" + (comboBonus > 0 ? " and +" + comboBonus + " combo bonus!" : "!"));
                if (comboBonus > 0) {
                    System.out.println("Combo streak at " + comboCount + "x – keep it going!");
                }
                gameLog.add("  [CORRECT] Correct! +" + pointsEarned + " total | Score: " + player.getScore());
                answered = true;
            } else {
                System.out.println("❌ Wrong! -" + DAMAGE_PER_WRONG + " health. Correct answer: " + question.getCorrectAnswer());
                System.out.println("Focus idea: review why this option is preferred so it sticks next time.");
                player.takeDamage(DAMAGE_PER_WRONG);
                comboCount = 0;
                gameLog.add("  [WRONG] Wrong - Health: " + player.getHealth());
                answered = true;
            }
            
            displayPlayerStatus();
        }
    }
    
    private void displayPlayerStatus() {
        System.out.println();
        System.out.println(player.toString());
    }
    
    // ========================================================
    // GAME END & RESULTS
    // ========================================================
    /**
     * Finalizes the session, persists results, and thanks the player.
     */
    private void endGame() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════╗");
        
        String gameResult;
        if (currentLevelNumber > MAX_LEVELS) {
            System.out.println("║         CONGRATULATIONS! YOU WON!              ║");
            System.out.println("║       You've mastered all levels!              ║");
            gameResult = "VICTORY - All levels completed!";
        } else {
            System.out.println("║              GAME OVER                         ║");
            System.out.println("║        Your health reached zero...             ║");
            gameResult = "GAME OVER - Health depleted at Level " + currentLevelNumber;
        }
        
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║                                                ║");
        System.out.println("║  FINAL STATS:                                  ║");
        System.out.println("║  " + player.toString() + "                     ║");
        System.out.println("║                                                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        
        // Add final stats to log
        gameLog.add("");
        gameLog.add("================================================");
        gameLog.add("GAME RESULT: " + gameResult);
        gameLog.add("================================================");
        gameLog.add("");
        gameLog.add("FINAL STATISTICS:");
        gameLog.add("  Player: " + player.getUsername());
        gameLog.add("  Final Score: " + player.getScore());
        gameLog.add("  Final Health: " + player.getHealth());
        gameLog.add("  Levels Completed: " + (currentLevelNumber > MAX_LEVELS ? MAX_LEVELS : currentLevelNumber - 1) + "/" + MAX_LEVELS);
        gameLog.add("  Game Ended: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        gameLog.add("");
        gameLog.add("================================================");
        
        // Save game log to file
        saveGameLog();
        
        leaderboard.addEntry(player.getUsername(), player.getScore());
        leaderboard.save();
        System.out.println();
        System.out.println("Your score has been saved!");
        System.out.println("Game log saved to: " + getGameLogFilename());
        
        System.out.println();
        System.out.println("Press Enter to return to main menu...");
        scanner.nextLine();
    }
    
    private String getGameLogFilename() {
        String timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        return "gamelog_" + player.getUsername() + "_" + timestamp + ".txt";
    }
    
    private void saveGameLog() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(getGameLogFilename()))) {
            for (String line : gameLog) {
                writer.println(line);
            }
        } catch (java.io.IOException e) {
            System.err.println("Error saving game log: " + e.getMessage());
        }
    }
    
    private void exitGame() {
        System.out.println();
        System.out.println("Thanks for playing JavaVenture!");
        System.out.println("See you next time!");
        isGameRunning = false;
    }

    /**
     * Confirms and clears saved leaderboard entries.
     */
    private void resetLeaderboard() {
        System.out.println();
        System.out.print("Reset leaderboard? This cannot be undone (Y/N): ");
        String response = scanner.nextLine().trim();
        if (response.equalsIgnoreCase("Y")) {
            leaderboard.clearAll();
            System.out.println("Leaderboard cleared.");
        } else {
            System.out.println("Leaderboard reset canceled.");
        }
    }

    // ========================================================
    // INPUT VALIDATION HELPERS
    // ========================================================
    /**
     * Reads an integer with bounds and optional exit keyword support.
     */
    private Integer readIntWithExit(String prompt, int min, int max, boolean allowExit) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (allowExit && (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit"))) {
                return null;
            }
            Integer parsed = parseAnswer(input, min, max);
            if (parsed != null && parsed >= min && parsed <= max) {
                return parsed;
            }
            System.out.println("Please enter a valid number between " + min + " and " + max + ".");
        }
    }

    /**
     * Parses an integer safely, returning null on failure.
     */
    private Integer parseAnswer(String input, int min, int max) {
        try {
            int value = Integer.parseInt(input);
            if (value < min || value > max) {
                return null;
            }
            return value;
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    // ========================================================
    // UTILITY METHODS
    // ========================================================
    /**
     * Simulates a screen clear to keep console output readable.
     */
    private void clearScreen() {
        // Keep it light to avoid flooding console buffers
        for (int i = 0; i < 2; i++) {
            System.out.println();
        }
    }
    
    /**
     * Prints current run statistics alongside persistent metrics.
     */
    private void displayStatistics() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  GAME STATISTICS                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║                                                          ║");
        System.out.println("║  CURRENT SESSION:                                        ║");
        if (player != null && totalQuestionsAsked > 0) {
            System.out.println("║  Player: " + player.getUsername() + "                                       ║");
            System.out.println("║  [QUESTIONS] Questions Answered: " + totalQuestionsAsked + "                  ║");
            System.out.println("║  [CORRECT] Correct Answers : " + totalCorrectAnswers + "                      ║");
            System.out.println("║  [ACCURACY] Accuracy        : " + String.format("%.1f", (totalCorrectAnswers * 100.0 / totalQuestionsAsked)) + "%              ║");
            System.out.println("║  [HINT] Hints Used     : " + hintsUsed + "/" + MAX_HINTS + "                           ║");
            System.out.println("║  [COMBO] Current Combo  : " + comboCount + "x                              ║");
        } else {
            System.out.println("║  No active game session.                              ║");
        }
        System.out.println("║                                                          ║");
        System.out.println("║  OVERALL STATS:                                          ║");
        System.out.println("║  [MAP] Total Levels           : " + MAX_LEVELS + "                       ║");
        System.out.println("║  [QUESTION] Question Bank Size     : " + questionBank.getTotalQuestions() + "                  ║");
        System.out.println("║  [TROPHY] Leaderboard Entries    : " + leaderboard.getEntryCount() + "                    ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Renders a simple ASCII progress bar showing level progress.
     */
    private void displayProgressBar(int current, int total) {
        int barLength = 20;
        double progress = total == 0 ? 0 : (double) current / total;
        int filled = (int) Math.round(progress * barLength);
        filled = Math.max(0, Math.min(barLength, filled));
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < barLength; i++) {
            bar.append(i < filled ? '█' : '░');
        }
        int percent = (int) Math.round(progress * 100);
        System.out.println();
        System.out.printf("Progress [%s] %d/%d (%d%%)%n", bar.toString(), current, total, percent);
    }
    
    /**
     * Reveals one incorrect option to assist the player.
     */
    private void giveHint(Question question) {
        int correctIndex = question.getCorrectAnswerIndex();
        String[] choices = question.getChoices();
        
        System.out.println();
        System.out.println("  [HINT] Eliminating one wrong answer...");
        
        // Find a wrong answer to eliminate
        for (int i = 0; i < choices.length; i++) {
            if (i != correctIndex) {
                System.out.println("  Option " + (i + 1) + " is incorrect.");
                break;
            }
        }
        System.out.println();
    }
    
    // ========================================================
    // MAIN METHOD - Program Entry Point
    // ========================================================
    public static void main(String[] args) {
        JavaVenture game = new JavaVenture();
        game.start();
    }
}
