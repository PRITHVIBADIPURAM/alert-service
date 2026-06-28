package in.org.prithvi.booking_service.booking_service.Binanance;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;

@Service
@RequiredArgsConstructor
public class BinanceWebSocketClient {
    private final BinanceListener listener;


    @PostConstruct
    public   void  connect(){
        HttpClient httpClient = HttpClient.newHttpClient();

        httpClient.newWebSocketBuilder().buildAsync(URI.create( "wss://stream.binance.com:9443/stream?streams="
                        + "btcusdt@trade/"
                        + "ethusdt@trade/"
                        + "solusdt@trade/"
                        + "bnbusdt@trade/"
                        + "dogeusdt@trade"),
                listener);
    }
}
