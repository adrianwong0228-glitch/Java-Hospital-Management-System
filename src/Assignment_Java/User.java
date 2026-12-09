package Assignment_Java;

public abstract class User {

    private String userId;
    private String name;
    private String icNumber;
    private String phoneNumber;
    private String username;
    private String password;
    private String role;

    public User(String userId, String name, String icNumber,
                String phoneNumber, String username,
                String password, String role) {

        this.userId = userId;
        this.name = name;
        this.icNumber = icNumber;
        this.phoneNumber = phoneNumber;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getIcNumber() { return icNumber; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    protected void setName(String name) { this.name = name; }
    protected void setIcNumber(String icNumber) { this.icNumber = icNumber; }
    protected void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    protected void setUsername(String username) { this.username = username; }
    protected void setPassword(String password) { this.password = password; }
 
    public abstract void displayRole();
}
