/**
 * Leaderboard - Score Tracking System
 * Saves scores to CSV file, displays top 10 players.
 * 
 * OOP PRINCIPLE: ENCAPSULATION
 * - Private fields: entries list, filenames, max entries
 * - Public methods control access: addEntry(), display(), save(), load()
 * - File I/O details hidden inside private methods (saveDataFile, loadFromDataFile)
 * - Data validation happens internally, protecting data integrity
 * 
 * EXCEPTION HANDLING:
 * - try-catch for IOException when reading/writing CSV files
 * - try-catch for NumberFormatException when parsing scores
 * - Handles missing files gracefully (creates new if not found)
 * - Uses try-with-resources for automatic stream closing
 */
public class Leaderboard {
    private java.util.List<LeaderboardEntry> entries;
    private static final String DATA_FILENAME = "leaderboard.csv";
    private static final String PRETTY_FILENAME = "leaderboard.txt";
    private static final String LEGACY_FILENAME = "leaderboard.dat";
    private static final int MAX_ENTRIES = 10;
    
    public Leaderboard() {
        this.entries = new java.util.ArrayList<>();
        load();
    }
    
    /**
     * Adds or updates a leaderboard entry while keeping only the top entries.
     */
    public void addEntry(String username, int score) {
        try {
            LeaderboardEntry existingEntry = null;
            for (LeaderboardEntry entry : entries) {
                if (entry.getUsername().equalsIgnoreCase(username)) {
                    existingEntry = entry;
                    break;
                }
            }
            
            if (existingEntry != null) {
                if (score > existingEntry.getScore()) {
                    existingEntry.setScore(score);
                }
            } else {
                entries.add(new LeaderboardEntry(username, score));
            }
            
            java.util.Collections.sort(entries, java.util.Collections.reverseOrder());
            
            if (entries.size() > MAX_ENTRIES) {
                entries = new java.util.ArrayList<>(entries.subList(0, MAX_ENTRIES));
            }
            
        } catch (Exception e) {
            System.err.println("Error adding leaderboard entry: " + e.getMessage());
        }
    }
    
    /**
     * Displays the leaderboard on screen with formatted rows.
     */
    public void display() {
        System.out.println();
        System.out.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
        System.out.println("\u2551                    LEADERBOARD                     \u2551");
        System.out.println("\u2560\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2563");
        
        if (entries.isEmpty()) {
            System.out.println("\u2551  No entries yet. Be the first to play!            \u2551");
        } else {
            System.out.printf("\u2551  %-5s %-25s %15s  \u2551%n", "Rank", "Username", "Score");
            System.out.println("\u2551\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2551");
            
            for (int i = 0; i < entries.size(); i++) {
                LeaderboardEntry entry = entries.get(i);
                System.out.printf("\u2551  #%-4d %-25s %14d  \u2551%n", 
                                (i + 1), entry.getUsername(), entry.getScore());
            }
        }
        System.out.println("\u255a\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255d");
    }
    
    public void save() {
        saveDataFile();
        savePrettySnapshot();
    }

    private void saveDataFile() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.BufferedWriter(new java.io.FileWriter(DATA_FILENAME)))) {
            writer.println("username,score");
            for (LeaderboardEntry entry : entries) {
                writer.printf("%s,%d%n", entry.getUsername().replace(",", " ").trim(), entry.getScore());
            }
        } catch (java.io.IOException e) {
            System.err.println("Error saving leaderboard: " + e.getMessage());
        }
    }

    private void savePrettySnapshot() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(PRETTY_FILENAME))) {
            writer.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
            writer.println("\u2551            JAVAVENTURE LEADERBOARD                 \u2551");
            writer.println("\u2560\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2563");
            
            if (entries.isEmpty()) {
                writer.println("\u2551  No entries yet. Be the first to play!            \u2551");
            } else {
                writer.printf("\u2551  %-5s %-25s %15s  \u2551%n", "Rank", "Username", "Score");
                writer.println("\u2551\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2551");
                
                for (int i = 0; i < entries.size(); i++) {
                    LeaderboardEntry entry = entries.get(i);
                    writer.printf("\u2551  #%-4d %-25s %14d  \u2551%n", 
                                    (i + 1), entry.getUsername(), entry.getScore());
                }
            }
            
            writer.println("\u2560\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2563");
            writer.println("\u2551  Last updated: " + new java.util.Date() + "         \u2551");
            writer.println("\u255a\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255d");
            
        } catch (java.io.IOException e) {
            System.err.println("Error saving text file: " + e.getMessage());
        }
    }
    
    public void load() {
        java.util.List<LeaderboardEntry> loaded = loadFromDataFile();
        if (loaded.isEmpty()) {
            loaded = loadFromLegacyDat();
        }

        entries = loaded;
        java.util.Collections.sort(entries, java.util.Collections.reverseOrder());
        if (entries.size() > MAX_ENTRIES) {
            entries = new java.util.ArrayList<>(entries.subList(0, MAX_ENTRIES));
        }
        saveDataFile();
        savePrettySnapshot();
    }

    private java.util.List<LeaderboardEntry> loadFromDataFile() {
        java.nio.file.Path dataPath = java.nio.file.Paths.get(DATA_FILENAME);
        if (!java.nio.file.Files.exists(dataPath)) {
            return new java.util.ArrayList<>();
        }

        java.util.List<LeaderboardEntry> loaded = new java.util.ArrayList<>();
        try (java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(dataPath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("username")) {
                    continue; // skip header/blank lines
                }

                String[] parts = line.split(",");
                if (parts.length < 2) {
                    continue; // skip malformed line
                }

                String username = parts[0].trim();
                try {
                    int score = Integer.parseInt(parts[1].trim());
                    loaded.add(new LeaderboardEntry(username, score));
                } catch (NumberFormatException ignored) {
                    // skip malformed score
                }
            }
        } catch (java.io.IOException e) {
            System.err.println("Error loading leaderboard: " + e.getMessage());
        }
        return loaded;
    }

    @SuppressWarnings("unchecked")
    private java.util.List<LeaderboardEntry> loadFromLegacyDat() {
        java.nio.file.Path legacyPath = java.nio.file.Paths.get(LEGACY_FILENAME);
        if (!java.nio.file.Files.exists(legacyPath)) {
            return new java.util.ArrayList<>();
        }

        try (java.io.ObjectInputStream ois = new java.io.ObjectInputStream(new java.io.FileInputStream(LEGACY_FILENAME))) {
            Object obj = ois.readObject();
            if (obj instanceof java.util.List<?>) {
                return (java.util.List<LeaderboardEntry>) obj;
            }
        } catch (java.io.IOException | ClassNotFoundException e) {
            System.err.println("Error migrating legacy leaderboard: " + e.getMessage());
        }
        return new java.util.ArrayList<>();
    }
    
    public void deleteEntry(String username) {
        entries.removeIf(entry -> entry.getUsername().equalsIgnoreCase(username));
        save();
    }
    
    public void clearAll() {
        entries.clear();
        save();
    }

    public int getEntryCount() {
        return entries.size();
    }
}

class LeaderboardEntry implements Comparable<LeaderboardEntry> {
    private String username;
    private int score;
    
    public LeaderboardEntry(String username, int score) {
        this.username = username;
        this.score = score;
    }
    
    public String getUsername() {
        return username;
    }
    
    public int getScore() {
        return score;
    }
    
    public void setScore(int score) {
        this.score = score;
    }
    
    @Override
    public int compareTo(LeaderboardEntry other) {
        return Integer.compare(this.score, other.score);
    }
    
    @Override
    public String toString() {
        return username + ": " + score;
    }
}
