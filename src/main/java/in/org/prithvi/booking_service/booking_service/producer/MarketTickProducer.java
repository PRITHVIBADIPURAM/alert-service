package in.org.prithvi.booking_service.booking_service.producer;


import in.org.prithvi.booking_service.booking_service.dto.MarketTick;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.error.Mark;

@Service
@RequiredArgsConstructor
public class MarketTickProducer{



    private final KafkaTemplate<String, MarketTick> kafkaTemplate;



    public void publish(MarketTick tick){



        kafkaTemplate.send("market-ticks",tick.getSymbol(),tick);

    }



}
