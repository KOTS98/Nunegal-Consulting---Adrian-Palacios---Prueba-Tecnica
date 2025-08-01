package adrian.palacios.tech.domain.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class DomainException extends RuntimeException {
    private final HttpStatus status;
    private final String statusDescription;
    private final String classOfOrigin;

    public DomainException(HttpStatus status, String message, String classOfOrigin) {
        super(message);
        this.status = status;
        this.statusDescription = status.name();
        this.classOfOrigin = classOfOrigin;
    }
}
