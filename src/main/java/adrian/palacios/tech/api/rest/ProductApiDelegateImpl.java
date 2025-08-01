package adrian.palacios.tech.api.rest;

import adrian.palacios.tech.application.query.product.ProductDispatcher;
import adrian.palacios.tech.application.query.product.getSimilarProductsById.GetSimilarProductsByProductIdQuery;
import adrian.palacios.tech.model.ProductDetailDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductApiDelegateImpl implements ProductApiDelegate {
    private final ProductDispatcher dispatcher;

    @Override
    public ResponseEntity<Set<ProductDetailDto>> getProductSimilarids(String productId) {
        GetSimilarProductsByProductIdQuery query = GetSimilarProductsByProductIdQuery.builder()
                .productId(productId)
                .build();

        Set<ProductDetailDto> productDetails = dispatcher.dispatch(query);
        log.info("Product details retrieved: {}", productDetails);

        return ResponseEntity.ok(productDetails);
    }
}
