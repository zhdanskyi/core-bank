package spring.com.spring_initializer.propuesta.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/** Tabla {@code accounts} del ERD. Importes en BigDecimal / DECIMAL(19,4) (RNF-001). */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /** Número de cuenta en formato IBAN español (24 caracteres). */
    @Column(nullable = false, unique = true, length = 34)
    private String number;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    /** RF-013: cuenta nueva, activa y con saldo 0. */
    public static Account open(User user, String number) {
        Account a = new Account();
        a.user = user;
        a.number = number;
        a.balance = BigDecimal.ZERO.setScale(4);
        a.status = AccountStatus.ACTIVE;
        a.createdAt = Instant.now();
        return a;
    }

    public boolean isActive() {
        return status == AccountStatus.ACTIVE;
    }

    public boolean hasFundsFor(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }

    /** Solo debe llamarse con la fila bloqueada (PESSIMISTIC_WRITE) y tras validar fondos. */
    public void debit(BigDecimal amount) {
        if (!hasFundsFor(amount)) {
            throw new IllegalStateException("Saldo insuficiente: validar antes de debitar");
        }
        balance = balance.subtract(amount);
    }

    public void credit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
