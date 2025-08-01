package adrian.palacios.tech;

import adrian.palacios.tech.api.rest.ProductApiDelegateImpl;
import adrian.palacios.tech.api.rest.mappers.ProductDetailDtoMapper;
import adrian.palacios.tech.domain.model.Product;
import adrian.palacios.tech.domain.services.coreProduct.CoreProductService;
import adrian.palacios.tech.infraestructure.metric.MetricService;
import adrian.palacios.tech.model.ProductDetailDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@SpringBootTest
class ProductApiDelegateTests {

	@Autowired
	private ProductApiDelegateImpl productApiDelegate;

	@MockBean
	private CoreProductService coreProductService;

	@MockBean
	private ProductDetailDtoMapper productDetailDtoMapper;

	@MockBean
	private MetricService metricService;

	@Test
	void testGetProductSimilarIds_WithValidProductId_ProductExists() {
		String productId = "1";

		Set<Product> mockProducts = Set.of(
				Product.builder().id("2").name("Dress").price(new BigDecimal("19.99")).availability(true).build(),
				Product.builder().id("3").name("Blazer").price(new BigDecimal("29.99")).availability(false).build(),
				Product.builder().id("4").name("Boots").price(new BigDecimal("39.99")).availability(true).build()
		);

		Set<ProductDetailDto> expectedProductDetails = Set.of(
				new ProductDetailDto("2", "Dress", new BigDecimal("19.99"), true),
				new ProductDetailDto("3", "Blazer", new BigDecimal("29.99"), false),
				new ProductDetailDto("4", "Boots", new BigDecimal("39.99"), true)
		);

		when(coreProductService.getSimilarProductsByProductId(productId)).thenReturn(mockProducts);
		when(productDetailDtoMapper.toDto(mockProducts)).thenReturn(expectedProductDetails);
		doNothing().when(metricService).recordHttpRequestDuration(anyDouble());

		ResponseEntity<Set<ProductDetailDto>> response = productApiDelegate.getProductSimilarids(productId);

		assertEquals(ResponseEntity.ok(expectedProductDetails), response);

		verify(coreProductService, times(1)).getSimilarProductsByProductId(productId);
		verify(productDetailDtoMapper, times(1)).toDto(mockProducts);
		verify(metricService, times(1)).recordHttpRequestDuration(anyDouble());
	}

	@Test
	void testGetProductSimilarIds_WithValidProductId_ProductDoesntExist() {
		String productId = "999";
		Set<Product> emptyProducts = Set.of();
		Set<ProductDetailDto> emptyProductDetails = Set.of();

		when(coreProductService.getSimilarProductsByProductId(productId)).thenReturn(emptyProducts);
		when(productDetailDtoMapper.toDto(emptyProducts)).thenReturn(emptyProductDetails);
		doNothing().when(metricService).recordHttpRequestDuration(anyDouble());

		ResponseEntity<Set<ProductDetailDto>> response = productApiDelegate.getProductSimilarids(productId);

		assertEquals(ResponseEntity.ok(emptyProductDetails), response);

		verify(coreProductService, times(1)).getSimilarProductsByProductId(productId);
		verify(productDetailDtoMapper, times(1)).toDto(emptyProducts);
		verify(metricService, times(1)).recordHttpRequestDuration(anyDouble());
	}

	@Test
	void testGetProductSimilarIds_WithInvalidProductId() {
		String invalidProductId = "ABCD";

		try {
			productApiDelegate.getProductSimilarids(invalidProductId);
		} catch (Exception e) {
			verify(coreProductService, never()).getSimilarProductsByProductId(anyString());
			verify(productDetailDtoMapper, never()).toDto(any());
		}
	}
}
