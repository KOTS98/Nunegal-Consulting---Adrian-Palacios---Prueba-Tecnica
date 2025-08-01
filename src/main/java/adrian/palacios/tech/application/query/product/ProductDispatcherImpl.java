package adrian.palacios.tech.application.query.product;

import adrian.palacios.tech.application.query.product.getSimilarProductsById.GetSimilarProductsByProductIdHandler;
import adrian.palacios.tech.application.query.product.getSimilarProductsById.GetSimilarProductsByProductIdQuery;
import adrian.palacios.tech.model.ProductDetailDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class ProductDispatcherImpl implements ProductDispatcher {
    private final GetSimilarProductsByProductIdHandler handler;

    @Override
    public Set<ProductDetailDto> dispatch(GetSimilarProductsByProductIdQuery query) {
        return handler.handle(query);
    }
}
