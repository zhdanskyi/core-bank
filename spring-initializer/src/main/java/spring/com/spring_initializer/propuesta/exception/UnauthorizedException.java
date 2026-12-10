package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** HTTP UNAUTHORIZED con un código de error propio. */
public class UnauthorizedException extends BusinessException {

    public UnauthorizedException(String code, String message) {
        super(HttpStatus.UNAUTHORIZED, code, message);
    }
}
