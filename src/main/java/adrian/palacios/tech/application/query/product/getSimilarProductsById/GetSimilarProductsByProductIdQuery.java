package adrian.palacios.tech.application.query.product.getSimilarProductsById;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class GetSimilarProductsByProductIdQuery {
    private String productId;
}
