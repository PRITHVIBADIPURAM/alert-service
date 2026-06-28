package in.org.prithvi.booking_service.booking_service.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertTriggeredEvent {


    private String alertId;

    private String userId;

    private String symbol;

    private BigDecimal currentPrice;

    private BigDecimal targetPrice;

    private Instant triggeredAt;
}
