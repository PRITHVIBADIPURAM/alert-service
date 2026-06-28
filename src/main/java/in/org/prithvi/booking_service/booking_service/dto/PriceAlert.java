package in.org.prithvi.booking_service.booking_service.dto;


import in.org.prithvi.booking_service.booking_service.constant.AlertCondition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PriceAlert {

    private String alertId;

    private String userId;

    private  String symbol;

    private BigDecimal targetPrice;


    private AlertCondition alertCondition;
}
