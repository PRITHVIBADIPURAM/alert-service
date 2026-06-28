package in.org.prithvi.booking_service.booking_service.dto;


import in.org.prithvi.booking_service.booking_service.constant.AlertCondition;
import in.org.prithvi.booking_service.booking_service.constant.AlertStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AlertResponse {

    private  String alertId;

    private String userId;

    private  String symbol;

    private BigDecimal targetPrice;

    private AlertCondition alertCondition;

    private AlertStatus status;

}
