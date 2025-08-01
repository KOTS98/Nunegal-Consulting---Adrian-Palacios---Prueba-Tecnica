package adrian.palacios.tech.infraestructure.metric;

public interface MetricService {
    void recordHttpRequestDuration(Double duration);
}