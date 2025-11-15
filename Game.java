import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Game {
    protected User user;
    protected int score;
    protected int attempts;
    protected int maxAttempts;
    protected Random random;
    
    public Game(User user) {
        this.user = user;
        this.score = 0;
        this.attempts = 0;
        this.maxAttempts = 10;
        this.random = new Random();
    }
    
    // Common game methods
    public void incrementScore(int points) {
        this.score += points;
    }
    
    public void incrementAttempts() {
        this.attempts++;
    }
    
    public boolean hasAttemptsLeft() {
        return attempts < maxAttempts;
    }
    
    public int getRemainingAttempts() {
        return maxAttempts - attempts;
    }
    
    public int getScore() {
        return score;
    }
    
    public int getAttempts() {
        return attempts;
    }
    
    public User getUser() {
        return user;
    }
    
    public void resetGame() {
        this.score = 0;
        this.attempts = 0;
    }
    
    // Template method for game initialization
    public void initializeGame() {
        resetGame();
    }
}