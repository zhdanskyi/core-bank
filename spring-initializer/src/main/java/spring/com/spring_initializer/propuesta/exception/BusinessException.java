package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/**
 * Base de todas las excepciones de negocio (diagrama 13). Lleva el código HTTP y un código
 * estable ({@code INSUFFICIENT_FUNDS}...) que el frontend puede usar sin leer el texto.
 * GlobalExceptionHandler la convierte en ProblemDetail (RFC 7807).
 */
public class BusinessException extends RuntimeException {

    private final HttpStatus status;
    private final String code;

    public BusinessException(HttpStatus status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }
}
