package in.org.prithvi.booking_service.booking_service.consumers;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.org.prithvi.booking_service.booking_service.dto.MarketTick;
import in.org.prithvi.booking_service.booking_service.services.AlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@RequiredArgsConstructor
@Component
@Slf4j
public class MarketTickConsumer {

    private final AlertService alertService;


    @KafkaListener(topics = "market-ticks", groupId = "debug-group")
    public void consume(MarketTick tick) {
        try {
//            System.out.println("Received = " + tick);
            alertService.processTick(tick);

        }
        catch (Exception e ){
            log.error("Failed to parse market tick JSON: {}", tick, e);
        }
    }
}