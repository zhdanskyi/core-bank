package spring.com.spring_initializer.propuesta.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

/**
 * Tabla {@code idempotency_keys} del ERD (RB-002). La PK es la propia clave: si llegan dos
 * peticiones con la misma clave a la vez, la BD rechaza el segundo INSERT.
 *
 * <p>{@code keyValue} = {@code <userId>:<cabecera Idempotency-Key>}. Se prefija con el usuario
 * para que un cliente no pueda leer el resultado de otro reutilizando su clave.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "idempotency_keys")
public class IdempotencyKey {

    @Id
    @Column(name = "key_value", length = 200)
    private String keyValue;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaction_id", nullable = false, unique = true)
    private Transaction transaction;

    /** Respuesta guardada (jsonb en PostgreSQL). */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "stored_result")
    private String storedResult;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static IdempotencyKey of(String keyValue, Transaction transaction, String storedResult) {
        IdempotencyKey k = new IdempotencyKey();
        k.keyValue = keyValue;
        k.transaction = transaction;
        k.storedResult = storedResult;
        k.createdAt = Instant.now();
        return k;
    }
}
