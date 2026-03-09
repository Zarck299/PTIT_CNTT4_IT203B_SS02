package Bai4;

import java.util.*;
import java.util.stream.*;
import java.util.function.Supplier;
public class Main {

    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("alice"),
                new User("bob"),
                new User("charlie")
        );
        List<String> usernames = users.stream()
                .map(User::getUsername)
                .collect(Collectors.toList());
        usernames.forEach(System.out::println);
        Supplier<User> userSupplier = User::new;

        User newUser = userSupplier.get();
        System.out.println("New user: " + newUser.getUsername());
    }
}

class User {

    private String username;

    public User() {
        this.username = "defaultUser";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}