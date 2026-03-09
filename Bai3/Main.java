package Bai3;

public class Main {

    public static void main(String[] args) {

        User user = new User("123456");
        System.out.println("Authenticated: " + user.isAuthenticated());
        String encrypted = Authenticatable.encrypt("123456");
        System.out.println("Encrypted password: " + encrypted);
    }
}
@FunctionalInterface
interface Authenticatable {
    String getPassword();
    default boolean isAuthenticated() {
        return getPassword() != null && !getPassword().isEmpty();
    }
    static String encrypt(String rawPassword) {
        return "ENC_" + rawPassword.hashCode();
    }
}
class User implements Authenticatable {
    private String password;
    public User(String password) {
        this.password = password;
    }
    @Override
    public String getPassword() {
        return password;
    }
}