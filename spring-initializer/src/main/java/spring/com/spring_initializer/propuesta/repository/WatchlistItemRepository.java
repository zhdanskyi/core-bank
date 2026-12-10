package spring.com.spring_initializer.propuesta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.com.spring_initializer.propuesta.model.WatchlistItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Usado por MarketService [PROPUESTA]. */
@RepositoryRestResource(exported = false)
public interface WatchlistItemRepository extends JpaRepository<WatchlistItem, UUID> {

    List<WatchlistItem> findByUserIdOrderByCreatedAtAsc(UUID userId);

    boolean existsByUserIdAndTicker(UUID userId, String ticker);

    Optional<WatchlistItem> findByIdAndUserId(UUID id, UUID userId);
}
