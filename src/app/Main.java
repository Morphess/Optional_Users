package app;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        UserRepository repository = new UserRepository();

        repository.add(new User(1, "Ivan Petrenko", "ivan@gmail.com"));
        repository.add(new User(2, "Olena Shevchenko", "olena@gmail.com"));
        repository.add(new User(3, "Andrii Kovalenko", "andrii@gmail.com"));

        Optional<User> userById = repository.findUserById(2);
        if (userById.isPresent()) {
            System.out.println("User found by ID: " + userById.get());
        } else {
            System.out.println("User not found by ID.");
        }

        userById.map(User::getName)
                .ifPresent(name -> System.out.println("User name: " + name));
        System.out.println();

        Optional<User> userByEmail = repository.findUserByEmail("olena@gmail.com");
        if (userByEmail.isPresent()) {
            System.out.println("User found by email: " + userByEmail.get());
        } else {
            System.out.println("User not found by email.");
        }

        userByEmail.map(User::getEmail)
                .ifPresent(email -> System.out.println("Email: " + email));
        System.out.println();

        Optional<List<User>> allUsers = repository.findAllUsers();
        if (allUsers.isPresent()) {
            System.out.println("Users count: " + allUsers.get().size());
            allUsers.get().forEach(System.out::println);
        } else {
            System.out.println("No users found.");
        }
    }
}