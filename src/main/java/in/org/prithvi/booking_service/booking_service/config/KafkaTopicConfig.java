package in.org.prithvi.booking_service.booking_service.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.internals.Topic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic marketTicksTopic(){

        return TopicBuilder.name("market-ticks")
                .partitions(3)
                .replicas(1)
                .build();
    }


    @Bean
    public  NewTopic alertTriggeredTopic(){
        return  TopicBuilder.name("alert-triggered")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
