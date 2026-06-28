package in.org.prithvi.booking_service.booking_service.Binanance;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.org.prithvi.booking_service.booking_service.dto.BinanceStreamEvent;
import in.org.prithvi.booking_service.booking_service.dto.BinanceTradeEvent;
import in.org.prithvi.booking_service.booking_service.dto.MarketTick;
import in.org.prithvi.booking_service.booking_service.producer.MarketTickProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.net.http.WebSocket;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@Component
@RequiredArgsConstructor
public class BinanceListener implements WebSocket.Listener {

    private final ObjectMapper objectMapper;
    private final MarketTickProducer producer;

    // Buffer to accumulate message fragments
    private final StringBuilder messageBuffer = new StringBuilder();

    @Override
    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {

        // 1. Append the incoming chunk to our buffer
        messageBuffer.append(data);

        // 2. Only process when the complete message has arrived
        if (last) {
            String completeMessage = messageBuffer.toString().trim();messageBuffer.setLength(0); // Reset the buffer for the next message

            try {
                // Safety check for empty or non-JSON connection frames
                if (completeMessage.startsWith("{") || completeMessage.startsWith("[")) {

                    BinanceStreamEvent streamEvent = objectMapper.readValue(completeMessage, BinanceStreamEvent.class);
                    BinanceTradeEvent tradeEvent = streamEvent.getData();
                    MarketTick tick = MarketTick.builder()
                            .symbol(tradeEvent.getSymbol())
                            .price(new BigDecimal(tradeEvent.getPrice()))
                            .timestamp(
                                    Instant.ofEpochMilli(
                                            tradeEvent.getEventTime()
                                    )
                            )
                            .source("BINANCE")
                            .build();

                    producer.publish(tick);
                }
            } catch (Exception e) {
                System.err.println("Failed to parse full JSON message: " + completeMessage);
                e.printStackTrace();
            }
        }

        // Request 1 more message frame from the socket
        webSocket.request(1);

        return CompletableFuture.completedFuture(null);
    }
}
