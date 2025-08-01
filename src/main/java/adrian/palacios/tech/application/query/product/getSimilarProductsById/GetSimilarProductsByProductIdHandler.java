package adrian.palacios.tech.application.query.product.getSimilarProductsById;

import adrian.palacios.tech.api.rest.mappers.ProductDetailDtoMapper;
import adrian.palacios.tech.domain.model.Product;
import adrian.palacios.tech.domain.services.coreProduct.CoreProductService;
import adrian.palacios.tech.infraestructure.metric.MetricService;
import adrian.palacios.tech.model.ProductDetailDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetSimilarProductsByProductIdHandler {
    private final GetSimilarProductsByProductIdValidator validator;
    private final CoreProductService service;
    private final ProductDetailDtoMapper mapper;
    private final MetricService metricService;

    public Set<ProductDetailDto> handle(GetSimilarProductsByProductIdQuery query) {
        long startTime = System.currentTimeMillis();

        validator.validate(query);
        Set<Product> productDetailSet = service.getSimilarProductsByProductId(query.getProductId());

        if (productDetailSet.isEmpty()) {
            log.warn("No se encontraron productos similares para el ID: {}", query.getProductId());
        } else {
            log.info("Encontrados {} productos similares para el ID: {}",
                    productDetailSet.size(), query.getProductId());
        }

        double duration = System.currentTimeMillis() - startTime;
        metricService.recordHttpRequestDuration(duration);
        log.debug("Duración de la llamada: {}ms", duration);

        return mapper.toDto(productDetailSet);
    }
}
