import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private UserIdentifier identifier;
    private String password;
    private LocalDateTime lastLoginDate;

    private transient boolean isLoggedIn;

    public User(UserIdentifier identifier, String password) {
        this.identifier = identifier;
        this.password = password;
        this.isLoggedIn = false;
    }

    public UserIdentifier getIdentifier() {
        return identifier;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getLastLoginDate() {
        return lastLoginDate;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void login() {
        isLoggedIn = true;
        lastLoginDate = LocalDateTime.now();
    }

    public void logout() {
        isLoggedIn = false;
    }

    @Override
    public String toString() {
        return identifier.getId() + " | "
                + identifier.getName() + " | "
                + isLoggedIn;
    }
}