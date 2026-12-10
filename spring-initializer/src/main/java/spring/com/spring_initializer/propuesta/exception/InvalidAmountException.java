package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** Importe menor o igual que 0 o con más de 4 decimales. */
public class InvalidAmountException extends BusinessException {

    public InvalidAmountException() {
        super(HttpStatus.BAD_REQUEST, "INVALID_AMOUNT", "El importe debe ser mayor que 0 y tener como máximo 4 decimales");
    }
}
