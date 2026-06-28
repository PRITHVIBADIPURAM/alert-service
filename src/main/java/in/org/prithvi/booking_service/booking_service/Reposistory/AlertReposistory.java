package in.org.prithvi.booking_service.booking_service.Reposistory;

import in.org.prithvi.booking_service.booking_service.constant.AlertStatus;
import in.org.prithvi.booking_service.booking_service.dto.AlertResponse;
import in.org.prithvi.booking_service.booking_service.model.AlertEntity;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlertReposistory extends JpaRepository<AlertEntity,String> {


    List<AlertResponse> findByUserId(String userId);

    List<AlertEntity> findByUserIdAndStatus(String userId, AlertStatus status);


    List<AlertEntity> findByStatus(AlertStatus status);
}
