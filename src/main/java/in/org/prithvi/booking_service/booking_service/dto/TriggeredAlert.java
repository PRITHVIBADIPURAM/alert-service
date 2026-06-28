package in.org.prithvi.booking_service.booking_service.dto;


import in.org.prithvi.booking_service.booking_service.constant.AlertCondition;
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
public class TriggeredAlert {


    private String  alertId;

    private String userId;

    private  String symbol;

    private BigDecimal targetPrice;

    private BigDecimal currentPrice;

    private Instant triggeredAt;

}
