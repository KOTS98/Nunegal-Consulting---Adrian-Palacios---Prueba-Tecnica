package adrian.palacios.tech.infraestructure.metric.influx;

import adrian.palacios.tech.infraestructure.metric.model.Metric;
import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.WriteApiBlocking;
import com.influxdb.client.domain.WritePrecision;
import com.influxdb.client.write.Point;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Slf4j
public class InfluxMetricRepository {

    private final InfluxDBClient influxDBClient;
    private final InfluxConfig influxDBConfig;

    public void saveMetric(Metric metric) {
        try {
            WriteApiBlocking writeApi = influxDBClient.getWriteApiBlocking();

            Point point = Point.measurement(metric.getMetricName())
                    .addField("value", metric.getValue())
                    .time(metric.getTimestamp(), WritePrecision.NS);

            writeApi.writePoint(influxDBConfig.getBucket(), influxDBConfig.getOrg(), point);

            log.debug("Metric persisted: {} - {}",
                    metric.getMetricName(), metric.getValue());
        } catch (Exception e) {
            log.error("Error persisting metric to InfluxDB: {}", e.getMessage(), e);
        }
    }
}