package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private final List<User> userList = new ArrayList<>();

    public void add(User user) {
        userList.add(user);
    }

    public Optional<User> findUserById(int id) {
        return userList.stream()
                .filter(user -> id == user.getId())
                .findFirst();
    }
    public Optional<User> findUserByEmail(String email) {
        return userList.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Optional<List<User>> findAllUsers() {
        return userList.isEmpty() ? Optional.empty() : Optional.of(userList);
    }

}
