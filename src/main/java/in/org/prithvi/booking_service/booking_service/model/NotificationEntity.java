package in.org.prithvi.booking_service.booking_service.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.kafka.annotation.EnableKafka;

import java.time.Instant;

@Entity
@Builder
@Data
@Table(name="notifications")
@AllArgsConstructor
@NoArgsConstructor
public class NotificationEntity {

    @Id
    private String notificationId;

    private String userId;


    private String alertId;


    private  String message;


    private Instant createdAt;

    @Column(name = "is_read")
    private boolean read;
}
