package in.org.prithvi.booking_service.booking_service.services;


import in.org.prithvi.booking_service.booking_service.Reposistory.NotificationRepository;
import in.org.prithvi.booking_service.booking_service.model.NotificationEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {


    private  final NotificationRepository notificationRepository;

    public List<NotificationEntity> getNotifications(String userId){
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public void markAsRead(String notificationId){

        NotificationEntity notification =
                notificationRepository.findById(notificationId)
                        .orElseThrow(() -> new RuntimeException("Notification Not Found"));
        notification.setRead(true);

        notificationRepository.save(notification);
    }


    public long unreadCount(String userId){

        return notificationRepository
                .countByUserIdAndReadFalse(userId);
    }
}
