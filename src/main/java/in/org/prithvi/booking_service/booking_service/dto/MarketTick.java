package in.org.prithvi.booking_service.booking_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarketTick {


    private String symbol;


    private BigDecimal price;

    private Instant timestamp;

    private String   source;
}
