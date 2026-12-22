package io.github.aleksizo.usercrud;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class User {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final LocalDate birthday;
    private final String favMeal;

    @Setter
    private String password;
}
