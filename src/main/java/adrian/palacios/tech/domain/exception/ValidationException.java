package adrian.palacios.tech.domain.exception;

import org.springframework.http.HttpStatus;

public class ValidationException extends DomainException {
    public ValidationException(String message, String classOfOrigin) {
        super(HttpStatus.BAD_REQUEST, message, classOfOrigin);
    }
}
