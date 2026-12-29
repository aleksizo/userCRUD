package io.github.aleksizo.usercrud;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
public class User {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final LocalDate birthday;
    private String favMeal;
    @Setter
    private String password;
}
