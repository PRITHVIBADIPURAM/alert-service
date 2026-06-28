package in.org.prithvi.booking_service.booking_service.controller;


import in.org.prithvi.booking_service.booking_service.Reposistory.AlertReposistory;
import in.org.prithvi.booking_service.booking_service.dto.AlertResponse;
import in.org.prithvi.booking_service.booking_service.dto.PriceAlert;
import in.org.prithvi.booking_service.booking_service.model.AlertEntity;
import in.org.prithvi.booking_service.booking_service.services.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/alerts")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AlertController {


    private  final AlertService alertService;
    private final AlertReposistory alertReposistory;


    @PostMapping
    public ResponseEntity<Map<String,String>> createAlert(@RequestBody PriceAlert alert) throws Exception {
        alertService.createAlert(alert);
        return ResponseEntity.ok(
                Map.of("message", "Alert Created"));
    }


    @GetMapping("/getAlerts/{symbol}")
    public ResponseEntity<List<PriceAlert>> getAlerts(@PathVariable String symbol){
        return ResponseEntity.ok(alertService.getAlerts(symbol));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AlertResponse>> getAlertsByUsers(@PathVariable String userId){
        return ResponseEntity.ok(alertService.getAlertByUser(userId));
    }


    @GetMapping("/history/{userId}")
    public ResponseEntity<List<AlertEntity>> getTriggeredAlerts(@PathVariable String userId){
        return ResponseEntity.ok(alertService.getTriggeredAlertByUser(userId));
    }


    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<AlertEntity>> getActiveAlerts(@PathVariable String userId){
        return ResponseEntity.ok(alertService.getActiveAlerts(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<AlertEntity>> getActiveAlerts() {
        return ResponseEntity.ok(
                alertService.getActiveAlerts()
        );
    }




}
