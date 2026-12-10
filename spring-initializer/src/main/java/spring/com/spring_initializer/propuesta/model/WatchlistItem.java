package spring.com.spring_initializer.propuesta.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/** Tabla {@code watchlist_items} [PROPUESTA del documento]. Único (user_id, ticker). */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "watchlist_items",
        uniqueConstraints = @UniqueConstraint(name = "uk_watchlist_user_ticker", columnNames = {"user_id", "ticker"}))
public class WatchlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 15)
    private String ticker;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static WatchlistItem of(User user, String ticker) {
        WatchlistItem w = new WatchlistItem();
        w.user = user;
        w.ticker = ticker;
        w.createdAt = Instant.now();
        return w;
    }
}
