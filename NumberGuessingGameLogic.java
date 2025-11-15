import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberGuessingGameLogic extends Game {
    private int targetNumber;
    private int minRange;
    private int maxRange;
    private int currentGuess;
    
    public NumberGuessingGameLogic(User user) {
        super(user);
        this.minRange = 1;
        this.maxRange = 100;
        initializeGame();
    }
    
    @Override
    public void initializeGame() {
        super.initializeGame();
        generateNewNumber();
    }
    
    private void generateNewNumber() {
        targetNumber = random.nextInt(maxRange - minRange + 1) + minRange;
    }
    
    public String makeGuess(int guess) {
        if (!hasAttemptsLeft()) {
            return "No attempts left! The number was: " + targetNumber;
        }
        
        incrementAttempts();
        currentGuess = guess;
        
        if (guess == targetNumber) {
            int pointsEarned = calculatePoints();
            incrementScore(pointsEarned);
            String message = "Congratulations! You guessed the number " + targetNumber + 
                           " in " + attempts + " attempts! Points earned: " + pointsEarned;
            generateNewNumber();
            attempts = 0; // Reset attempts for new round
            return message;
        } else if (guess < targetNumber) {
            return "Too low! Try a higher number. Attempts left: " + getRemainingAttempts();
        } else {
            return "Too high! Try a lower number. Attempts left: " + getRemainingAttempts();
        }
    }
    
    private int calculatePoints() {
        // More points for fewer attempts
        int basePoints = 100;
        int bonusPoints = (maxAttempts - attempts) * 10;
        return basePoints + bonusPoints;
    }
    
    public int getTargetNumber() {
        return targetNumber;
    }
    
    public int getMinRange() {
        return minRange;
    }
    
    public int getMaxRange() {
        return maxRange;
    }
    
    public void setRange(int min, int max) {
        this.minRange = min;
        this.maxRange = max;
        generateNewNumber();
    }
}

// Game Screen GUI
class GameScreen extends JFrame {
    private NumberGuessingGameLogic game;
    private JLabel scoreLabel;
    private JLabel attemptsLabel;
    private JLabel hintLabel;
    private JTextField guessField;
    private JTextArea gameLog;
    private JButton guessButton;
    private JButton newGameButton;
    
    public GameScreen(User user) {
        this.game = new NumberGuessingGameLogic(user);
        
        setTitle("Number Guessing Game - Welcome " + user.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents();
        updateGameInfo();
        setVisible(true);
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Header Panel
        JPanel headerPanel = new JPanel(new GridLayout(2, 2, 10, 5));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(230, 230, 250));
        
        scoreLabel = new JLabel("Score: 0");
        attemptsLabel = new JLabel("Attempts: 0/10");
        hintLabel = new JLabel("Guess between 1-100");
        
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        hintLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        
        headerPanel.add(scoreLabel);
        headerPanel.add(attemptsLabel);
        headerPanel.add(hintLabel);
        
        // Game Log
        gameLog = new JTextArea(10, 30);
        gameLog.setEditable(false);
        gameLog.setBackground(new Color(245, 245, 245));
        gameLog.setBorder(BorderFactory.createTitledBorder("Game Log"));
        JScrollPane scrollPane = new JScrollPane(gameLog);
        
        // Input Panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        guessField = new JTextField(10);
        guessButton = new JButton("Guess");
        newGameButton = new JButton("New Game");
        
        guessButton.setBackground(new Color(70, 130, 180));
        guessButton.setForeground(Color.WHITE);
        newGameButton.setBackground(new Color(34, 139, 34));
        newGameButton.setForeground(Color.WHITE);
        
        inputPanel.add(new JLabel("Your Guess:"));
        inputPanel.add(guessField);
        inputPanel.add(guessButton);
        inputPanel.add(newGameButton);
        
        // Add components to frame
        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
        
        // Event Listeners
        guessButton.addActionListener(e -> processGuess());
        
        newGameButton.addActionListener(e -> startNewGame());
        
        guessField.addActionListener(e -> processGuess());
        
        // Welcome message
        gameLog.append("Welcome to the Number Guessing Game, " + game.getUser().getFullName() + "!\n");
        gameLog.append("I'm thinking of a number between 1 and 100.\n");
        gameLog.append("You have 10 attempts to guess it. Good luck!\n\n");
    }
    
    private void processGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText().trim());
            
            if (guess < game.getMinRange() || guess > game.getMaxRange()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a number between " + game.getMinRange() + " and " + game.getMaxRange(), 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String result = game.makeGuess(guess);
            gameLog.append("Guess #" + game.getAttempts() + ": " + guess + " - " + result + "\n");
            
            updateGameInfo();
            guessField.setText("");
            guessField.requestFocus();
            
            // Auto-scroll to bottom
            gameLog.setCaretPosition(gameLog.getDocument().getLength());
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid number", 
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void startNewGame() {
        game.initializeGame();
        gameLog.setText("");
        gameLog.append("New game started! Guess between " + game.getMinRange() + " and " + game.getMaxRange() + "\n\n");
        updateGameInfo();
        guessField.setText("");
        guessField.requestFocus();
    }
    
    private void updateGameInfo() {
        scoreLabel.setText("Score: " + game.getScore());
        attemptsLabel.setText("Attempts: " + game.getAttempts() + "/10");
        hintLabel.setText("Guess between " + game.getMinRange() + "-" + game.getMaxRange());
        
        if (!game.hasAttemptsLeft()) {
            guessButton.setEnabled(false);
            guessField.setEnabled(false);
            gameLog.append("Game Over! Click 'New Game' to play again.\n");
        } else {
            guessButton.setEnabled(true);
            guessField.setEnabled(true);
        }
    }
}