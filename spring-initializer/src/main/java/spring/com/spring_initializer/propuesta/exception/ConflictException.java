package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** HTTP CONFLICT con un código de error propio. */
public class ConflictException extends BusinessException {

    public ConflictException(String code, String message) {
        super(HttpStatus.CONFLICT, code, message);
    }
}
