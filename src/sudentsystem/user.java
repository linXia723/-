package sudentsystem;

public class user {
    private String username;
    private String password;
    private String userId;
    private String phoneNumber;

    public user() {
    }


    public user(String username, String password, String userId, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.userId = userId;
        this.phoneNumber = phoneNumber;
    }
}
