package spring.com.spring_initializer.propuesta.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Tabla {@code transactions} del ERD. Append-only (RB-005): {@code @Immutable} hace que
 * Hibernate ignore cualquier cambio después del INSERT, y no hay setters.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Immutable
@Entity
@Table(name = "transactions", indexes = {
        @Index(name = "idx_transactions_from", columnList = "from_account_id, created_at"),
        @Index(name = "idx_transactions_to", columnList = "to_account_id, created_at")
})
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_account_id")
    private Account fromAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_account_id")
    private Account toAccount;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionType type;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static Transaction transfer(Account from, Account to, BigDecimal amount) {
        Transaction t = new Transaction();
        t.fromAccount = from;
        t.toAccount = to;
        t.amount = amount;
        t.type = TransactionType.TRANSFER;
        t.createdAt = Instant.now();
        return t;
    }
}
