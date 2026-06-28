package in.org.prithvi.booking_service.booking_service.services;


import in.org.prithvi.booking_service.booking_service.dto.BinanceTradeEvent;
import in.org.prithvi.booking_service.booking_service.dto.MarketTick;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Component
public class MarketTickMapper {

    public MarketTick map(BinanceTradeEvent tradeEvent) {
        return MarketTick.builder()
                .symbol(tradeEvent.getSymbol())
                .price(new BigDecimal(tradeEvent.getPrice()))
                .timestamp(Instant.ofEpochMilli(tradeEvent.getEventTime()))
                .source("BINANCE")
                .build();
    }
}
