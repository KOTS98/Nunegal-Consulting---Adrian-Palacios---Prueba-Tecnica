package adrian.palacios.tech;

import adrian.palacios.tech.domain.services.coreProduct.CoreProductServiceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Import;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@Import(CoreProductServiceConfig.class)
@EnableCaching
@EnableRetry
public class Main {

	public static void main(String[] args) {
		SpringApplication.run(Main.class, args);
	}
}
