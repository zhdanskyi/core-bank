package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** HTTP FORBIDDEN con un código de error propio. */
public class ForbiddenException extends BusinessException {

    public ForbiddenException(String code, String message) {
        super(HttpStatus.FORBIDDEN, code, message);
    }
}
