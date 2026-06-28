package in.org.prithvi.booking_service.booking_service.services;


import com.fasterxml.jackson.core.JsonProcessingException;
import in.org.prithvi.booking_service.booking_service.Reposistory.AlertReposistory;
import in.org.prithvi.booking_service.booking_service.constant.AlertCondition;
import in.org.prithvi.booking_service.booking_service.constant.AlertStatus;
import in.org.prithvi.booking_service.booking_service.dto.*;
import in.org.prithvi.booking_service.booking_service.model.AlertEntity;
import in.org.prithvi.booking_service.booking_service.producer.AlertTriggeredProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AlertService {


    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;
    private final AlertTriggeredProducer alertTriggeredProducer;
    private final AlertReposistory alertReposistory;

    public void createAlert(PriceAlert alert) throws Exception {

        String key = "alerts:" + alert.getSymbol();

        String json = objectMapper.writeValueAsString(alert);

        System.out.println("Saving Alert = " + json);

        redisTemplate.opsForSet().add(key, json);

        System.out.println(
                "Total Alerts = " + redisTemplate.opsForSet().size(key));

        AlertEntity entity =
                AlertEntity.builder()
                        .userId(alert.getUserId())
                        .symbol(alert.getSymbol())
                        .targetPrice(alert.getTargetPrice())
                        .alertCondition(alert.getAlertCondition())
                        .status(AlertStatus.ACTIVE)
                        .createdAt(Instant.now())
                        .build();

        alertReposistory.save(entity);

        System.out.println("Alert Saved To Redis And MySQL");
    }

    public List<AlertEntity> getActiveAlerts() {
        return alertReposistory.findByStatus(
                AlertStatus.ACTIVE
        );
    }



    public List<PriceAlert> getAlerts(String symbol) {

        String key = "alerts:" + symbol;

        return redisTemplate.opsForSet()
                .members(key)
                .stream()
                .map(json -> {
                    try {
                        return objectMapper.readValue(
                                json,
                                PriceAlert.class
                        );
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList();
    }

    public List<AlertResponse> getAlertByUser(String userId) {
        return alertReposistory.findByUserId(userId);
    }


    public List<AlertEntity> getTriggeredAlertByUser(String userId){
        return  alertReposistory.findByUserIdAndStatus(userId,AlertStatus.TRIGGERED);
    }

    public List<AlertEntity> getActiveAlerts(String userId){
        return alertReposistory.findByUserIdAndStatus(userId,AlertStatus.ACTIVE);
    }

    public void processTick(MarketTick tick) {

        String key = "alerts:" + tick.getSymbol();
        Set<String> alerts = redisTemplate.opsForSet().members(key);
        if (alerts == null || alerts.isEmpty()) {return;}
        alerts.forEach(alertJson -> {
            try {
                PriceAlert alert = objectMapper.readValue(alertJson, PriceAlert.class);
                if (isTriggered(alert, tick)) {
                    AlertTriggeredEvent event =
                            AlertTriggeredEvent.builder().alertId(alert.getAlertId())
                                    .userId(alert.getUserId())
                                    .symbol(alert.getSymbol())
                                    .targetPrice(alert.getTargetPrice())
                                    .currentPrice(tick.getPrice())
                                    .triggeredAt(Instant.now())
                                    .build();
                    alertTriggeredProducer.publish(event);
                    AlertEntity entity =
                            alertReposistory.findById(
                                    alert.getAlertId()).orElse(null);
                    if(entity != null){
                        entity.setStatus(AlertStatus.TRIGGERED);alertReposistory.save(entity);
                    }
                    redisTemplate.opsForSet().remove(key, alertJson);
                }
            } catch (Exception e) {

            }
        });
    }


    private boolean isTriggered(PriceAlert alert, MarketTick tick) {

        BigDecimal currentPrice = tick.getPrice();

        BigDecimal targetPrice = alert.getTargetPrice();

        if (alert.getAlertCondition() == AlertCondition.ABOVE) {
            return currentPrice.compareTo(targetPrice) > 0;
        }
        return currentPrice.compareTo(
                targetPrice
        ) < 0;
    }



    public void deleteAlert(String alertId) {

        AlertEntity entity =
                alertReposistory.findById(alertId)
                        .orElseThrow(
                                () -> new RuntimeException("Alert not found")
                        );

        entity.setStatus(AlertStatus.CANCELLED);

        alertReposistory.save(entity);

        removeFromRedis(entity);
    }

    private void removeFromRedis(AlertEntity entity) {

        String key = "alerts:" + entity.getSymbol();
        Set<String> alerts = redisTemplate.opsForSet().members(key);
        if (alerts == null) {return;}
        alerts.forEach(alertJson -> {
            try {
                PriceAlert alert = objectMapper.readValue(alertJson, PriceAlert.class);

                if (alert.getAlertId().equals(entity.getAlertId())) {
                    redisTemplate.opsForSet().remove(key, alertJson);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void flushRedis() {

        redisTemplate.getConnectionFactory()
                .getConnection()
                .serverCommands()
                .flushAll();
    }
}
