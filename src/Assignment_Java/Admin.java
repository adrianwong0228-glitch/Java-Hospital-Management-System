package Assignment_Java;

public class Admin extends User {

    public Admin(String userId, String name,
                 String icNumber, String phoneNumber,
                 String username, String password) {

        super(userId, name, icNumber, phoneNumber,
              username, password, "ADMIN");
    }

    @Override
    public void displayRole() {
        System.out.println("User Role: Administrative Staff");
    }
}
