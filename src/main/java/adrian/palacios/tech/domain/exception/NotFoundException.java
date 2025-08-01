package adrian.palacios.tech.domain.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends DomainException {
    public NotFoundException(String message, String classOfOrigin) {
        super(HttpStatus.NOT_FOUND, message, classOfOrigin);
    }
}