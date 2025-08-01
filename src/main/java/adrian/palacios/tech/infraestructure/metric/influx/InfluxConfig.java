package adrian.palacios.tech.infraestructure.metric.influx;

import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.InfluxDBClientFactory;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "influxdb")
@Data
public class InfluxConfig {
    private String url;
    private String org;
    private String bucket;

    @Bean
    public InfluxDBClient getInfluxClient() {
        return InfluxDBClientFactory.create(url);
    }
}