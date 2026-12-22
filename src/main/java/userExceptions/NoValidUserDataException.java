package userExceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class NoValidUserDataException extends RuntimeException {

    public NoValidUserDataException(String message) {
        super(message);
    }
}
