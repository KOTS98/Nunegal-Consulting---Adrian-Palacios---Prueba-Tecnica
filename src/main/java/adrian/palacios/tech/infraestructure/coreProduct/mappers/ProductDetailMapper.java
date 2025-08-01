package adrian.palacios.tech.infraestructure.coreProduct.mappers;

import adrian.palacios.tech.domain.model.Product;
import adrian.palacios.tech.infrastructure.coreProduct.model.ProductDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface ProductDetailMapper {
    Product toDomain(ProductDetail productDetail);
}
