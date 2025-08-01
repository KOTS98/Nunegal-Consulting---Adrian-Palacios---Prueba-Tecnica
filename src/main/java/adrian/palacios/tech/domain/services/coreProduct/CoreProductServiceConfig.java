package adrian.palacios.tech.domain.services.coreProduct;

import adrian.palacios.tech.infrastructure.coreProduct.api.CoreProductApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@Slf4j
public class CoreProductServiceConfig {

    @Bean
    @Primary
    public CoreProductApi coreProductApi() {
        return new CoreProductApi();
    }
}