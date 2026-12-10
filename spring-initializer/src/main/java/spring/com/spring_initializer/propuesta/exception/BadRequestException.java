package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** HTTP BAD_REQUEST con un código de error propio. */
public class BadRequestException extends BusinessException {

    public BadRequestException(String code, String message) {
        super(HttpStatus.BAD_REQUEST, code, message);
    }
}
