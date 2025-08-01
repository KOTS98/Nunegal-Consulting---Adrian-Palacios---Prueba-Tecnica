package adrian.palacios.tech.infraestructure.metric.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class Metric {
    private String metricName;
    private Double value;

    @Builder.Default
    private Instant timestamp = Instant.now();
}