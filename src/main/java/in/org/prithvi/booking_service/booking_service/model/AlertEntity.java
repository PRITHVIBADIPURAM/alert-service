package in.org.prithvi.booking_service.booking_service.model;


import in.org.prithvi.booking_service.booking_service.constant.AlertCondition;
import in.org.prithvi.booking_service.booking_service.constant.AlertStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.Instant;


@Entity
@Table(name = "alerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertEntity {

    @Id
    @UuidGenerator
    private String alertId;

    private String userId;

    private String symbol;

    private BigDecimal targetPrice;

    @Enumerated(EnumType.STRING)
    private AlertCondition alertCondition;

    @Enumerated(EnumType.STRING)
    private AlertStatus status;

    private Instant createdAt;
}
