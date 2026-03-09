package Bai6;

public class Main {
    public static void main(String[] args) {
        User user = new User("alice");
        UserProcessor processor = UserUtils::convertToUpperCase;
        String result = processor.process(user);

        System.out.println(result);
    }
}
@FunctionalInterface
interface UserProcessor {
    String process(User u);
}
class UserUtils {
    public static String convertToUpperCase(User u) {
        return u.getUsername().toUpperCase();
    }
}
class User {
    private String username;
    public User(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }
}