import java.io.*;
import java.util.HashMap;
import java.util.Map;

class User {
    private String fullName;
    private String email;
    private String username;
    private String password;
    
    public User(String fullName, String email, String username, String password) {
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
    }
    
    // Getters
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    
    @Override
    public String toString() {
        return fullName + "," + email + "," + username + "," + password;
    }
    
    public static User fromString(String data) {
        String[] parts = data.split(",");
        if (parts.length == 4) {
            return new User(parts[0], parts[1], parts[2], parts[3]);
        }
        return null;
    }
}

class UserManager {
    private static final String USERS_DIR = "users";
    private static final String USER_FILE_PREFIX = "user_";
    
    static {
        // Create users directory if it doesn't exist
        File dir = new File(USERS_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }
    }
    
    public static boolean registerUser(User user) {
        try {
            File userFile = new File(USERS_DIR + File.separator + USER_FILE_PREFIX + user.getUsername() + ".txt");
            if (userFile.exists()) {
                return false; // Username already taken
            }
            
            FileWriter writer = new FileWriter(userFile);
            writer.write(user.toString());
            writer.close();
            return true;
            
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static User authenticateUser(String username, String password) {
        try {
            File userFile = new File(USERS_DIR + File.separator + USER_FILE_PREFIX + username + ".txt");
            if (!userFile.exists()) {
                return null; // User not found
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(userFile));
            String userData = reader.readLine();
            reader.close();
            
            User user = User.fromString(userData);
            if (user != null && user.getPassword().equals(password)) {
                return user;
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static boolean isUsernameTaken(String username) {
        File userFile = new File(USERS_DIR + File.separator + USER_FILE_PREFIX + username + ".txt");
        return userFile.exists();
    }
}