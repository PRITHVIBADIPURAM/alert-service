package in.org.prithvi.booking_service.booking_service.controller;

import in.org.prithvi.booking_service.booking_service.Reposistory.NotificationRepository;
import in.org.prithvi.booking_service.booking_service.model.NotificationEntity;
import in.org.prithvi.booking_service.booking_service.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    private final NotificationRepository notificationRepository;

    @GetMapping("/{userId}")
    public ResponseEntity<List<NotificationEntity>> getNotifications(@PathVariable String userId){
        return ResponseEntity.ok(notificationService.getNotifications(userId));
    }

    @PatchMapping("/{notificationId}/read")
    public ResponseEntity<String>
    markAsRead(
            @PathVariable String notificationId) {

        notificationService.markAsRead(notificationId);

        return ResponseEntity.ok(
                "Notification marked as read"
        );
    }

    @GetMapping("/{userId}/unread-count")
    public ResponseEntity<Long>
    unreadCount(
            @PathVariable String userId){

        return ResponseEntity.ok(
                notificationService.unreadCount(userId)
        );
    }

}
