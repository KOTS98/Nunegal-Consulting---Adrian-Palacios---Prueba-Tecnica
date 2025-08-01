package adrian.palacios.tech.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private String id;
    private String name;
    private BigDecimal price;
    private Boolean availability;

    @Override
    public String toString() {
        return String.format("Id: %s, Name: %s, Price: %s, Availability: %s", id, name, price, availability);
    }
}
