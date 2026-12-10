package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** RB-010: origen o destino no está ACTIVE. */
public class AccountNotActiveException extends BusinessException {

    public AccountNotActiveException(String which) {
        super(HttpStatus.BAD_REQUEST, "ACCOUNT_NOT_ACTIVE", "La cuenta " + which + " no está activa");
    }
}
