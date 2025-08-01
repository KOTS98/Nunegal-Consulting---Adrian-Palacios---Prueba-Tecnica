package adrian.palacios.tech.domain.services.coreProduct;

import adrian.palacios.tech.domain.exception.NotFoundException;
import adrian.palacios.tech.domain.model.Product;
import adrian.palacios.tech.infraestructure.coreProduct.mappers.ProductDetailMapper;
import adrian.palacios.tech.infrastructure.coreProduct.api.CoreProductApi;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Set;

@Component
@Slf4j
@RequiredArgsConstructor
public class CoreProductCacheableOperations {

    private final CoreProductApi coreProductApi;
    private final ProductDetailMapper mapper;

    @CircuitBreaker(name = "similarProducts", fallbackMethod = "getSimilarProductsIdsFallback")
    @Retryable(
            backoff = @Backoff(delay = 2000, multiplier = 1.5)
    )
    @Cacheable(value = "similarProductIds", key = "#productId")
    public Set<String> getSimilarProductsIds(String productId) {
        try {
            log.debug("Obteniendo IDs de productos similares para: {}", productId);
            return coreProductApi.getProductSimilarids(productId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new NotFoundException(
                    String.format("No se encuentra ningún producto con ID %s", productId),
                    CoreProductService.class.getSimpleName());
        }
    }

    @CircuitBreaker(name = "productDetails", fallbackMethod = "getProductFallback")
    @Retryable(
            backoff = @Backoff(delay = 2000, multiplier = 1.5)
    )
    @Cacheable(value = "products", key = "#productId")
    public Product getProduct(String productId) {
        try {
            log.debug("Obteniendo producto: {}", productId);
            return mapper.toDomain(coreProductApi.getProductProductId(productId));
        } catch (HttpClientErrorException.NotFound ex) {
            log.warn("No se encuentra ningún producto con ID {}", productId);
            return null;
        }
    }

    public Set<String> getSimilarProductsIdsFallback(String productId, NotFoundException ex) {
        log.warn("Circuit breaker activado para productos similares de {}: {}", productId, ex.getMessage());
        throw ex;
    }

    public Product getProductFallback(String productId, Exception ex) {
        log.warn("Circuit breaker activado para producto {}: {}", productId, ex.getMessage());
        return null;
    }
}