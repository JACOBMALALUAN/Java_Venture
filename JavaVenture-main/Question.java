/**
 * Question - Trivia Question Model
 * Stores question text, choices, and correct answer index.
 * 
 * OOP PRINCIPLE: ENCAPSULATION
 * - All fields are private (questionText, choices, correctAnswerIndex)
 * - Accessed only through getters (getQuestionText, getChoices, etc.)
 * - checkAnswer() method encapsulates answer validation logic
 * - Internal data structure is hidden from external classes
 */
public class Question {
    private String questionText;
    private String[] choices;
    private int correctAnswerIndex;
    
    public Question(String questionText, String[] choices, int correctAnswerIndex) {
        this.questionText = questionText;
        this.choices = choices;
        this.correctAnswerIndex = correctAnswerIndex;
    }
    
    /**
     * @return the prompt shown to the player.
     */
    public String getQuestionText() {
        return questionText;
    }
    
    /**
     * @return all available answer choices in order.
     */
    public String[] getChoices() {
        return choices;
    }
    
    /**
     * @return zero-based index of the correct answer within the choices array.
     */
    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }
    
    /**
     * Checks a supplied answer index against the correct one.
     */
    public boolean checkAnswer(int answerIndex) {
        return answerIndex == correctAnswerIndex;
    }
    
    public String getCorrectAnswer() {
        return choices[correctAnswerIndex];
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(questionText).append("\n");
        for (int i = 0; i < choices.length; i++) {
            sb.append((i + 1)).append(". ").append(choices[i]).append("\n");
        }
        return sb.toString();
    }
}
