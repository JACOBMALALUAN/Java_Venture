/**
 * QuestionBank - Database of Java Programming Questions
 * Contains 40 questions with shuffled deck system to avoid repeats.
 * 
 * OOP PRINCIPLES: ENCAPSULATION & ABSTRACTION
 * - ENCAPSULATION: Private question list and deck; public getNextQuestion()
 * - ABSTRACTION: Hides shuffling logic; caller just asks for next question
 * - Internal deck management is invisible to JavaVenture class
 * - Simple interface: getNextQuestion(), resetDeck(), getTotalQuestions()
 * 
 * EXCEPTION HANDLING:
 * - Handles empty deck condition by automatically reshuffling
 * - Prevents null pointer exceptions with deck state checks
 */
public class QuestionBank {
    private java.util.List<Question> questions;
    private java.util.Random random;
    private java.util.Deque<Question> questionDeck;
    
    public QuestionBank() {
        this.questions = new java.util.ArrayList<>();
        this.random = new java.util.Random();
        this.questionDeck = new java.util.ArrayDeque<>();
        initializeQuestions();
        reshuffleDeck();
    }
    
    private void initializeQuestions() {
        // Question 1
        addQuestion("Which keyword is used to create a class in Java?",
                   new String[]{"object", "class", "new"},
                   1);
        
        // Question 2
        addQuestion("Which symbol ends a Java statement?",
                   new String[]{",", ";", ":"},
                   1);
        
        // Question 3
        addQuestion("Which method is the entry point of a Java program?",
                   new String[]{"start()", "run()", "main()"},
                   2);
        
        // Question 4
        addQuestion("Java is a ____ language.",
                   new String[]{"low-level", "high-level", "machine-level"},
                   1);
        
        // Question 5
        addQuestion("Which keyword creates an object?",
                   new String[]{"new", "class", "import"},
                   0);
        
        // Question 6
        addQuestion("Which data type stores whole numbers?",
                   new String[]{"int", "double", "char"},
                   0);
        
        // Question 7
        addQuestion("Which operator is used for addition?",
                   new String[]{"*", "+", "/"},
                   1);
        
        // Question 8
        addQuestion("What does JVM stand for?",
                   new String[]{"Java Variable Machine", "Java Virtual Machine", "Joint Virtual Method"},
                   1);
        
        // Question 9
        addQuestion("Which is used to store text?",
                   new String[]{"int", "String", "double"},
                   1);
        
        // Question 10
        addQuestion("What is the correct way to write a comment?",
                   new String[]{"// comment", "\\ comment", "** comment"},
                   0);
        
        // Question 11
        addQuestion("Which loop runs at least once?",
                   new String[]{"for", "do-while", "while"},
                   1);
        
        // Question 12
        addQuestion("Which keyword stops a loop?",
                   new String[]{"break", "stop", "exit"},
                   0);
        
        // Question 13
        addQuestion("Which operator compares two values?",
                   new String[]{"==", "=", "==="},
                   0);
        
        // Question 14
        addQuestion("What is used to read user input in Java?",
                   new String[]{"Reader", "Scanner", "InputClass"},
                   1);
        
        // Question 15
        addQuestion("Which keyword is used to inherit a class?",
                   new String[]{"implement", "extends", "inherit"},
                   1);
        
        // Question 16
        addQuestion("Which is NOT a Java primitive type?",
                   new String[]{"float", "String", "boolean"},
                   1);
        
        // Question 17
        addQuestion("The value of true or false is stored in which type?",
                   new String[]{"boolean", "char", "int"},
                   0);
        
        // Question 18
        addQuestion("Which symbol is used for multiplication?",
                   new String[]{"*", "x", "%"},
                   0);
        
        // Question 19
        addQuestion("Which package is imported for Scanner?",
                   new String[]{"java.util", "java.scan", "java.input"},
                   0);
        
        // Question 20
        addQuestion("Which is used to define a constant?",
                   new String[]{"final", "const", "static"},
                   0);
        
        // Question 21
        addQuestion("Which keyword is used to exit a method and return a value?",
                   new String[]{"stop", "return", "break"},
                   1);
        
        // Question 22
        addQuestion("Java code is saved in a file with extension:",
                   new String[]{".jav", ".class", ".java"},
                   2);
        
        // Question 23
        addQuestion("What does OOP stand for?",
                   new String[]{"Object-Oriented Programming", "Open Output Program", "Object Order Process"},
                   0);
        
        // Question 24
        addQuestion("Which access modifier allows access everywhere?",
                   new String[]{"private", "protected", "public"},
                   2);
        
        // Question 25
        addQuestion("Arrays in Java start at index:",
                   new String[]{"0", "1", "-1"},
                   0);
        
        // Question 26
        addQuestion("Which keyword is used to create an interface?",
                   new String[]{"interface", "implements", "extends"},
                   0);
        
        // Question 27
        addQuestion("A char is enclosed in:",
                   new String[]{"\" \"", "' '", "( )"},
                   1);
        
        // Question 28
        addQuestion("Which operator gets the remainder?",
                   new String[]{"/", "%", "*"},
                   1);
        
        // Question 29
        addQuestion("What is used to group multiple cases in switch?",
                   new String[]{"go", "break", "case"},
                   2);
        
        // Question 30
        addQuestion("Which loop repeats a fixed number of times?",
                   new String[]{"for", "while", "do-while"},
                   0);
        
        // Question 31
        addQuestion("Java supports inheritance using:",
                   new String[]{"extends", "includes", "inherits"},
                   0);
        
        // Question 32
        addQuestion("Which keyword creates a subclass object?",
                   new String[]{"this", "new", "super"},
                   1);
        
        // Question 33
        addQuestion("Which is a correct boolean literal?",
                   new String[]{"yes", "true", "ok"},
                   1);
        
        // Question 34
        addQuestion("Which operator is used for logical AND?",
                   new String[]{"&&", "||", "!"},
                   0);
        
        // Question 35
        addQuestion("Which method prints without a newline?",
                   new String[]{"println()", "print()", "printf()"},
                   1);
        
        // Question 36
        addQuestion("What is used to catch exceptions?",
                   new String[]{"try", "catch", "try-catch"},
                   2);
        
        // Question 37
        addQuestion("An array in Java is a:",
                   new String[]{"class", "method", "data structure"},
                   2);
        
        // Question 38
        addQuestion("Which is used for string comparison?",
                   new String[]{"equals()", "compare()", "=="},
                   0);
        
        // Question 39
        addQuestion("Which keyword creates a subclass constructor call?",
                   new String[]{"this", "super", "base"},
                   1);
        
        // Question 40
        addQuestion("Java was developed by:",
                   new String[]{"Microsoft", "Sun Microsystems", "IBM"},
                   1);
    }
    
    private void addQuestion(String text, String[] choices, int correctIndex) {
        questions.add(new Question(text, choices, correctIndex));
    }
    
    public Question getNextQuestion() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Question bank is empty!");
        }

        if (questionDeck.isEmpty()) {
            reshuffleDeck();
        }

        Question next = questionDeck.pollFirst();
        if (next == null) {
            reshuffleDeck();
            next = questionDeck.pollFirst();
        }
        return next;
    }

    /**
     * Maintains a shuffled queue so questions do not repeat until the set cycles.
     */
    private void reshuffleDeck() {
        java.util.List<Question> copy = new java.util.ArrayList<>(questions);
        java.util.Collections.shuffle(copy, random);
        questionDeck.clear();
        questionDeck.addAll(copy);
    }

    /**
     * Resets the question deck for a new game session.
     */
    public void resetDeck() {
        reshuffleDeck();
    }

    // Legacy-friendly alias to avoid breaking callers that expect random draw
    public Question getRandomQuestion() {
        return getNextQuestion();
    }
    
    public int getTotalQuestions() {
        return questions.size();
    }
}
