package adrian.palacios.tech.application.query.product;

import adrian.palacios.tech.application.query.product.getSimilarProductsById.GetSimilarProductsByProductIdQuery;
import adrian.palacios.tech.model.ProductDetailDto;

import java.util.Set;

public interface ProductDispatcher {
    Set<ProductDetailDto> dispatch(GetSimilarProductsByProductIdQuery query);
}
