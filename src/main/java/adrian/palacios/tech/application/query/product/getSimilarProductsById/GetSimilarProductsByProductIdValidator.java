package adrian.palacios.tech.application.query.product.getSimilarProductsById;

import adrian.palacios.tech.domain.exception.ValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetSimilarProductsByProductIdValidator {
    private static final String simpleClassName = GetSimilarProductsByProductIdValidator.class.getSimpleName();

    public void validate(GetSimilarProductsByProductIdQuery query) {
        String productId = query.getProductId();

        try {
            Integer.parseInt(productId);
        } catch (NumberFormatException ex) {
            throw new ValidationException(
                    String.format("El ID de producto '%s' no es un entero válido.", productId),
                    simpleClassName
            );
        }
    }
}
