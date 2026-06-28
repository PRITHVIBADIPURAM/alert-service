package in.org.prithvi.booking_service.booking_service.controller;

import in.org.prithvi.booking_service.booking_service.services.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final SimpMessagingTemplate messagingTemplate;

    private  final AlertService alertService;

    @GetMapping("/test")
    public String test(){

        messagingTemplate.convertAndSend("/topic/notifications/101", "HELLO FROM WEBSOCKET");
        return "sent";
    }


    @DeleteMapping("/flush")
    public ResponseEntity<String> flushRedis() {

        alertService.flushRedis();

        return ResponseEntity.ok("Redis flushed");
    }
}
