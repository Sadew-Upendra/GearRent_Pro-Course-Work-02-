package lk.ijse.util;

import lk.ijse.entity.UserEntity;

public class SessionManager {
    private static SessionManager instance;
    private UserEntity currentUser;
    
    private SessionManager() {}
    
    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public void setCurrentUser(UserEntity user) {
        this.currentUser = user;
    }

    public UserEntity getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public void logout() {
        currentUser = null;
    }
    
    public boolean hasRole(String role) {
        return currentUser != null && currentUser.getRole().equals(role);
    }
    
    public boolean isAdmin() {
        return hasRole("Admin");
    }
    
    public boolean isBranchManager() {
        return hasRole("Branch Manager");
    }
    
    public boolean isStaff() {
        return hasRole("Staff");
    }
}
