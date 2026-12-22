package io.github.aleksizo.usercrud;

import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User("Anna", "Kowalska", "anna.kowalska@example.com", LocalDate.of(1995, 3, 14), "pizza", "haslo123"));
        users.add(new User("Piotr", "Nowak", "piotr.nowak@example.com", LocalDate.of(1990, 7, 2), "pierogi", "tajne456"));
        users.add(new User("Maria", "Wiśniewska", "maria.wisniewska@example.com", LocalDate.of(2000, 11, 25), "sushi", "qwerty789"));
    }

    public List<User> findAll() {
        return List.copyOf(users);
    }

    public List<User> findByFavMeal(String favMeal) {
        return users.stream()
                .filter(user -> user.getFavMeal().equalsIgnoreCase(favMeal))
                .toList();
    }

    public Optional<User> findByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }

    public User save(User user) {
        users.add(user);
        return user;
    }

    public void delete(User user) {
        users.remove(user);
    }
}
