package in.org.prithvi.booking_service.booking_service.Reposistory;

import in.org.prithvi.booking_service.booking_service.model.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<NotificationEntity,String> {


    List<NotificationEntity> findByUserIdOrderByCreatedAtDesc(String userId);

    long countByUserIdAndReadFalse(String userId);}
