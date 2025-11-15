import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberGuessingGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginRegisterScreen();
        });
    }
}

class LoginRegisterScreen extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel loginPanel;
    private JPanel registerPanel;
    
    public LoginRegisterScreen() {
        setTitle("Number Guessing Game - Login/Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents();
        setVisible(true);
    }
    
    private void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        createLoginPanel();
        createRegisterPanel();
        
        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }
    
    private void createLoginPanel() {
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Login to Game", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 180));
        
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        
        JButton goToRegisterButton = new JButton("Don't have an account? Register");
        goToRegisterButton.setForeground(new Color(70, 130, 180));
        goToRegisterButton.setBorderPainted(false);
        goToRegisterButton.setContentAreaFilled(false);
        
        // Layout
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        loginPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        loginPanel.add(usernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        loginPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        loginPanel.add(passwordField, gbc);
        
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 3;
        loginPanel.add(loginButton, gbc);
        
        gbc.gridy = 4;
        loginPanel.add(goToRegisterButton, gbc);
        
        // Event Listeners
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            User user = UserManager.authenticateUser(username, password);
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login successful! Welcome " + user.getFullName());
                new GameScreen(user);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        goToRegisterButton.addActionListener(e -> cardLayout.show(mainPanel, "Register"));
        
        mainPanel.add(loginPanel, "Login");
    }
    
    private void createRegisterPanel() {
        registerPanel = new JPanel(new GridBagLayout());
        registerPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Create Account", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 180));
        
        JTextField fullNameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JPasswordField confirmPasswordField = new JPasswordField(20);
        
        JButton registerButton = new JButton("Register");
        registerButton.setBackground(new Color(70, 130, 180));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        
        JButton goToLoginButton = new JButton("Already have an account? Login");
        goToLoginButton.setForeground(new Color(70, 130, 180));
        goToLoginButton.setBorderPainted(false);
        goToLoginButton.setContentAreaFilled(false);
        
        // Layout
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 0;
        registerPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        registerPanel.add(new JLabel("Full Name:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        registerPanel.add(fullNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        registerPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        registerPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        registerPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        registerPanel.add(usernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        registerPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        registerPanel.add(passwordField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        registerPanel.add(new JLabel("Confirm Password:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 5;
        registerPanel.add(confirmPasswordField, gbc);
        
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 6;
        registerPanel.add(registerButton, gbc);
        
        gbc.gridy = 7;
        registerPanel.add(goToLoginButton, gbc);
        
        // Event Listeners
        registerButton.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());
            
            // Validation
            if (fullName.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email address", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (password.length() < 6) {
                JOptionPane.showMessageDialog(this, "Password must be at least 6 characters long", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (UserManager.isUsernameTaken(username)) {
                JOptionPane.showMessageDialog(this, "Username already taken", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            User newUser = new User(fullName, email, username, password);
            if (UserManager.registerUser(newUser)) {
                JOptionPane.showMessageDialog(this, "Registration successful! You can now login.");
                cardLayout.show(mainPanel, "Login");
                // Clear fields
                fullNameField.setText("");
                emailField.setText("");
                usernameField.setText("");
                passwordField.setText("");
                confirmPasswordField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        goToLoginButton.addActionListener(e -> cardLayout.show(mainPanel, "Login"));
        
        mainPanel.add(registerPanel, "Register");
    }
    
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".") && email.length() > 5;
    }
}