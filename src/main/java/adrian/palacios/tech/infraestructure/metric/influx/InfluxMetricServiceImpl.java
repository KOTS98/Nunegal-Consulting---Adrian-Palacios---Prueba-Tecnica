package adrian.palacios.tech.infraestructure.metric.influx;

import adrian.palacios.tech.infraestructure.metric.model.Metric;
import adrian.palacios.tech.infraestructure.metric.MetricService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InfluxMetricServiceImpl implements MetricService {

    private final InfluxMetricRepository metricRepository;

    @Override
    public void recordHttpRequestDuration(Double duration) {
        if (duration != null) {
            Metric durationMetric = Metric.builder()
                    .metricName("http_req_duration")
                    .value(duration)
                    .build();

            try {
                metricRepository.saveMetric(durationMetric);
                log.debug("HTTP duration metric recorded successfully: {}ms", duration);
            } catch (Exception e) {
                log.error("Failed to record HTTP duration metric: {}ms", duration, e);
            }
        }
    }
}