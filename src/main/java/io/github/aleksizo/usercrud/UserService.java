package io.github.aleksizo.usercrud;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import userExceptions.NoValidUserDataException;
import userExceptions.UserAlreadyExistsException;
import userExceptions.UserNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapping::toDto)
                .toList();
    }

    public List<UserDto> getUsersByFavMeal(String favMeal) {
        return userRepository.findByFavMeal(favMeal).stream()
                .map(UserMapping::toDto)
                .toList();
    }

    public UserDto addUser(CreateUserCommand command) {
        validate(command);
        if (userRepository.existsByEmail(command.email())) {
            throw new UserAlreadyExistsException(command.email());
        }
        User saved = userRepository.save(UserMapping.toUser(command));
        return UserMapping.toDto(saved);
    }

    public void updatePassword(String email, UpdatePasswordCommand command) {
        if (command == null || isBlank(command.password())) {
            throw new NoValidUserDataException("Password must not be blank");
        }
        User user = findUser(email);
        user.setPassword(command.password());
    }

    public void deleteUser(String email) {
        userRepository.delete(findUser(email));
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

    private void validate(CreateUserCommand command) {
        if (command == null
                || isBlank(command.firstName())
                || isBlank(command.lastName())
                || isBlank(command.email())
                || isBlank(command.favMeal())
                || isBlank(command.password())
                || command.birthday() == null) {
            throw new NoValidUserDataException("All user fields are required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
