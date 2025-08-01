package adrian.palacios.tech.api.rest.mappers;

import adrian.palacios.tech.domain.model.Product;
import adrian.palacios.tech.model.ProductDetailDto;
import org.mapstruct.Mapper;

import java.util.Set;

@Mapper
public interface ProductDetailDtoMapper {
    Set<ProductDetailDto> toDto(Set<Product> productDetail);
}
