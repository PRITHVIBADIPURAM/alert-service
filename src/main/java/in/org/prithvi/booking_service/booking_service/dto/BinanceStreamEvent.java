package in.org.prithvi.booking_service.booking_service.dto;


import jakarta.annotation.sql.DataSourceDefinition;
import lombok.Data;

@Data
public class BinanceStreamEvent{


    private  String stream;

    private  BinanceTradeEvent data;
}

