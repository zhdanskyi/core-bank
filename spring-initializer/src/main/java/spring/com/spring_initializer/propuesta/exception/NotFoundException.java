package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** HTTP NOT_FOUND con un código de error propio. */
public class NotFoundException extends BusinessException {

    public NotFoundException(String code, String message) {
        super(HttpStatus.NOT_FOUND, code, message);
    }
}
