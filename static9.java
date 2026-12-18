public class Q9_LoginSecurityManagement {
    static final int MAX_LOGIN_ATTEMPTS;

    static {
        MAX_LOGIN_ATTEMPTS = 3;
        System.out.println("Security policy loaded. Maximum attempts: " + MAX_LOGIN_ATTEMPTS);
    }

    String username;
    int loginAttempts = 0;
    boolean locked = false;
    String correctPassword;

    Q9_LoginSecurityManagement(String username, String correctPassword) {
        this.username = username;
        this.correctPassword = correctPassword;
    }

    boolean login(String enteredPassword) {
        if (!canAttemptLogin(this)) {
            System.out.println(username + ": Account is locked. Login denied.");
            return false;
        }

        if (correctPassword.equals(enteredPassword)) {
            System.out.println(username + ": Login successful.");
            loginAttempts = 0;
            return true;
        }

        loginAttempts++;
        System.out.println(username + ": Incorrect password. Attempt "
                + loginAttempts + " of " + MAX_LOGIN_ATTEMPTS + ".");

        if (loginAttempts >= MAX_LOGIN_ATTEMPTS) {
            locked = true;
            System.out.println(username + ": Account locked.");
        }
        return false;
    }

    static boolean canAttemptLogin(Q9_LoginSecurityManagement user) {
        return !user.locked && user.loginAttempts < MAX_LOGIN_ATTEMPTS;
    }

    public static void main(String[] args) {
        Q9_LoginSecurityManagement user1 =
                new Q9_LoginSecurityManagement("arun", "pass123");
        Q9_LoginSecurityManagement user2 =
                new Q9_LoginSecurityManagement("bala", "hello");
        Q9_LoginSecurityManagement user3 =
                new Q9_LoginSecurityManagement("cathy", "java");

        user1.login("pass123");       // Successful login
        user2.login("wrong");
        user2.login("wrong");
        user2.login("wrong");         // Account becomes locked
        user2.login("hello");         // Denied because account is locked
        user3.login("wrong");
        user3.login("java");          // Successful login
    }
}
