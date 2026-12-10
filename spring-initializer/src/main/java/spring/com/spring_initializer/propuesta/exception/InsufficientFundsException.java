package spring.com.spring_initializer.propuesta.exception;

import org.springframework.http.HttpStatus;

/** RB-001: saldo origen menor que el importe. */
public class InsufficientFundsException extends BusinessException {

    public InsufficientFundsException() {
        super(HttpStatus.BAD_REQUEST, "INSUFFICIENT_FUNDS", "Saldo insuficiente en la cuenta origen");
    }
}
