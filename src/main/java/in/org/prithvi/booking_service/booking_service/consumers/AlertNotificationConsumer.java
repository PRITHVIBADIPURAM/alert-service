package in.org.prithvi.booking_service.booking_service.consumers;

import in.org.prithvi.booking_service.booking_service.Reposistory.NotificationRepository;
import in.org.prithvi.booking_service.booking_service.dto.AlertTriggeredEvent;
import in.org.prithvi.booking_service.booking_service.model.NotificationEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@RequiredArgsConstructor
@Component
@Slf4j
public class AlertNotificationConsumer {

    private final NotificationRepository notificationRepository;

    private final SimpMessagingTemplate messagingTemplate;

    @KafkaListener(topics = "alert-triggered", groupId = "notification-group")
    public void consume(AlertTriggeredEvent event){

        NotificationEntity notification = NotificationEntity.builder()
                        .notificationId(UUID.randomUUID().toString())
                        .userId(event.getUserId())
                        .alertId(event.getAlertId())
                        .message(event.getSymbol() + " crossed target price " + event.getTargetPrice())
                        .createdAt(Instant.now())
                        .read(false)
                        .build();
        NotificationEntity saved = notificationRepository.save(notification);
        messagingTemplate.convertAndSend(
                "/topic/notifications/" + event.getUserId(), saved);
        log.info(
                "Notification pushed to user {}",
                event.getUserId()
        );
    }
}