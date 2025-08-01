package adrian.palacios.tech.application.exception;

import adrian.palacios.tech.domain.exception.DomainException;
import adrian.palacios.tech.model.Error;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Error> handleDomainException(DomainException ex) {
        return ResponseEntity.status(ex.getStatus()).body(Error.builder()
                .statusCode(ex.getStatus().value())
                .statusCodeDescription(ex.getStatusDescription())
                .classOfOrigin(ex.getClassOfOrigin())
                .message(ex.getMessage())
                .build());
    }

    // Aqui podría añadir controles para excepciones específicas, en caso de necesitar inyectar información adicional.
}
