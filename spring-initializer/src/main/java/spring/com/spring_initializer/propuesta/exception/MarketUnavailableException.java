package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** 503 del diagrama 05b: el microservicio de mercados no responde. */
public class MarketUnavailableException extends BusinessException {

    public MarketUnavailableException() {
        super(HttpStatus.SERVICE_UNAVAILABLE, "MARKET_UNAVAILABLE", "El servicio de mercados no está disponible");
    }
}
