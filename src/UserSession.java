/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author F_Reza
 */
public class UserSession {

    private static UserSession instance;

    private int userId;
    private String userName;
    private String displayName;
    private String userType;

    // Private constructor
    private UserSession() {}

    // Singleton instance
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    // Set session info
    public void setSession(int userId, String userName, String displayName, String userType) {
        this.userId = userId;
        this.userName = userName;
        this.displayName = displayName;
        this.userType = userType;
    }

    // Getters
    public int getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getDisplayName() { return displayName; }
    public String getUserType() { return userType; }

    // Clear session on logout
    public void clearSession() {
        userId = 0;
        userName = null;
        displayName = null;
        userType = null;
        instance = null;
    }
}
