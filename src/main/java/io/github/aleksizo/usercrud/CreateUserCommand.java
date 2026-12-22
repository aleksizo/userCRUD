package io.github.aleksizo.usercrud;

import java.time.LocalDate;

public record CreateUserCommand(String firstName, String lastName, String email, LocalDate birthday, String favMeal, String password) {
}
