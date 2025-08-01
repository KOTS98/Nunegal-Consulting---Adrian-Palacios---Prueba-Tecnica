package adrian.palacios.tech.domain.services.coreProduct;

import adrian.palacios.tech.domain.model.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class CoreProductService {

    private final CoreProductCacheableOperations coreProductCacheableOperations;

    public Set<Product> getSimilarProductsByProductId(String productId) {
        Set<String> similarProductsIds = coreProductCacheableOperations.getSimilarProductsIds(productId);

        Set<CompletableFuture<Product>> futures = similarProductsIds.stream()
                .map(id -> CompletableFuture.supplyAsync(() -> coreProductCacheableOperations.getProduct(id)))
                .collect(Collectors.toSet());

        return futures.stream()
                .map(CompletableFuture::join)
                .filter(Objects::nonNull) // Filtrar productos inexistentes
                .collect(Collectors.toSet());
    }
}