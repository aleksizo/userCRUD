package io.github.aleksizo.usercrud;

public final class UserMapping {

    private UserMapping() {
    }

    public static UserDto toDto(User user) {
        return new UserDto(user.getFirstName(), user.getLastName(), user.getEmail(), user.getFavMeal());
    }

    public static User toUser(CreateUserCommand command) {
        return new User(command.firstName(), command.lastName(), command.email(), command.birthday(), command.favMeal(), command.password());
    }
}
