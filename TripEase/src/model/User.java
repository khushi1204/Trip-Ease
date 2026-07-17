package model;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;

    // Default Constructor
    public User() {
    }

    // Parameterized Constructor
    public User(int userId, String fullName, String email, String password, String phone) {
        this.userId = userId;
        this.name = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    // Getters

    public int getUserId() {
        return userId;
    }

    public String getFullName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    // Setters

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setFullName(String fullName) {
        this.name = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}