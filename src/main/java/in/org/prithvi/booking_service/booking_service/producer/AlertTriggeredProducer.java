package in.org.prithvi.booking_service.booking_service.producer;


import in.org.prithvi.booking_service.booking_service.dto.AlertTriggeredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AlertTriggeredProducer {


    private  final KafkaTemplate<String, AlertTriggeredEvent> kafkaTemplate;

    public  void publish(AlertTriggeredEvent event){

        kafkaTemplate.send("alert-triggered",event.getUserId(),event);
    }
}
